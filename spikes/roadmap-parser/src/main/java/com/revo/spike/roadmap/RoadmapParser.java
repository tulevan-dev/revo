package com.revo.spike.roadmap;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

final class RoadmapParser {
    static final String SOURCE_FORMAT = "econ-prompts-v1";
    private static final long MAX_BYTES = 2L * 1024 * 1024;

    // Consume whole comments and script elements before looking at their attributes.
    private static final Pattern SCRIPT = Pattern.compile(
            "<!--.*?-->|<script(?=\\s|>)([^>]*+)>(.*?)</script\\s*>",
            Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern ATTRIBUTE =
            Pattern.compile("([^\\s=/]+)(?:\\s*=\\s*(?:\"([^\"]*)\"|'([^']*)'|([^\\s]+)))?");
    private static final JsonMapper JSON = JsonMapper.builder()
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
            .enable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)
            .build();

    Roadmap parse(Path file) throws IOException {
        if (Files.size(file) > MAX_BYTES) {
            throw new IllegalArgumentException("Roadmap exceeds 2 MiB");
        }
        return parseHtml(Files.readString(file, StandardCharsets.UTF_8));
    }

    Roadmap parseHtml(String html) {
        JsonNode root;
        try {
            root = JSON.readTree(embeddedJson(html));
        } catch (JacksonException ignored) {
            throw new IllegalArgumentException("Invalid JSON in script id=data");
        }
        String key = text(root, "key");
        if (!key.equals("speaking")) {
            throw new IllegalArgumentException("Expected roadmap key speaking");
        }
        JsonNode entries = root.path("days");
        if (!entries.isArray() || entries.isEmpty()) {
            throw new IllegalArgumentException("Expected a nonempty days array");
        }
        List<Day> days = new ArrayList<>();
        for (JsonNode entry : entries) {
            Day day = parseDay(entry);
            if (day.number() != days.size() + 1) {
                throw new IllegalArgumentException("Day numbers must start at 1 and be consecutive");
            }
            if (!days.isEmpty() && !day.date().equals(days.getLast().date().plusDays(1))) {
                throw new IllegalArgumentException("Dates must be consecutive in source order");
            }
            days.add(day);
        }
        return new Roadmap(SOURCE_FORMAT, key, text(root, "headline"), text(root, "desc"), List.copyOf(days));
    }

    private static String embeddedJson(String html) {
        var scripts = SCRIPT.matcher(html);
        String json = null;
        while (scripts.find()) {
            if (scripts.group(1) == null || !hasDataId(scripts.group(1))) {
                continue;
            }
            if (json != null) {
                throw new IllegalArgumentException("Multiple script elements with id=data");
            }
            json = scripts.group(2);
        }
        if (json == null) {
            throw new IllegalArgumentException("Missing script id=data");
        }
        return json;
    }

    private static boolean hasDataId(String attributes) {
        var matcher = ATTRIBUTE.matcher(attributes);
        while (matcher.find()) {
            if (matcher.group(1).equalsIgnoreCase("id")) {
                return "data".equals(matcher.group(2)) || "data".equals(matcher.group(3))
                        || "data".equals(matcher.group(4));
            }
        }
        return false;
    }

    private static Day parseDay(JsonNode entry) {
        JsonNode number = entry.path("n");
        if (!number.isIntegralNumber() || !number.canConvertToInt()) {
            throw new IllegalArgumentException("Expected integer n");
        }
        LocalDate date;
        try {
            date = LocalDate.parse(text(entry, "date"));
        } catch (DateTimeParseException ignored) {
            throw new IllegalArgumentException("Expected an ISO date");
        }
        String kind = text(entry, "kind");
        if (!kind.equals("lesson") && !kind.equals("review")) {
            throw new IllegalArgumentException("Expected kind lesson or review");
        }
        String prompt = text(entry, "prompt");
        if (prompt.isBlank()) {
            throw new IllegalArgumentException("Expected a nonblank prompt");
        }
        LessonPrompt lesson = kind.equals("lesson") ? LessonPrompt.parse(prompt) : null;
        return new Day(number.intValue(), date, text(entry, "phase"), text(entry, "title"), kind, prompt, lesson);
    }

    private static String text(JsonNode node, String field) {
        JsonNode value = node.path(field);
        if (!value.isString()) {
            throw new IllegalArgumentException("Expected text field " + field);
        }
        return value.stringValue();
    }

    record Roadmap(String sourceFormat, String key, String headline, String description, List<Day> days) {}

    record Day(int number, LocalDate date, String phase, String title, String kind, String prompt, LessonPrompt lesson) {}
}
