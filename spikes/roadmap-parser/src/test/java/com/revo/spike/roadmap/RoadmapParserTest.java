package com.revo.spike.roadmap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RoadmapParserTest {
    private final RoadmapParser parser = new RoadmapParser();

    @Test
    void parsesConsecutiveDaysAndPreservesKinds() throws Exception {
        var roadmap = parser.parse(fixture());

        assertEquals("econ-prompts-v1", roadmap.sourceFormat());
        assertEquals(List.of(1, 2, 3, 4, 5),
                roadmap.days().stream().map(RoadmapParser.Day::number).toList());
        assertEquals(List.of("lesson", "lesson", "lesson", "lesson", "review"),
                roadmap.days().stream().map(RoadmapParser.Day::kind).toList());
        assertEquals(LocalDate.of(2026, 11, 16), roadmap.days().getFirst().date());
        assertEquals(LocalDate.of(2026, 11, 20), roadmap.days().getLast().date());
    }

    @Test
    void readsVietnameseTextAsUtf8() throws Exception {
        var roadmap = parser.parse(fixture());

        assertEquals("Lộ trình tiếng Việt", roadmap.headline());
        assertEquals("Giới thiệu bản thân", roadmap.days().getFirst().title());
        assertEquals("Ôn tập cuối tuần.", roadmap.days().getLast().prompt());
    }

    @Test
    void extractsAllEightFieldsFromALessonAndLeavesReviewAsRawPrompt() throws Exception {
        var days = parser.parse(fixture()).days();

        var expected = new LessonPrompt("Giới thiệu bản thân", "Nói rõ vai trò", "Không có",
                List.of("Tôi đang học", "Tôi thích", "Mục tiêu của tôi"), "Present simple",
                "Gặp đồng nghiệp mới", "Tell me about yourself.", "Nói đủ hai câu");
        assertEquals(expected, days.getFirst().lesson());
        assertTrue(days.getFirst().lesson().hasAllFields());
        assertNull(days.getLast().lesson());
    }

    @Test
    void returnsEmptyFieldsWhenLessonLabelsAreMissing() throws Exception {
        var lesson = parser.parse(fixture()).days().get(1).lesson();

        assertEquals(new LessonPrompt("Ôn từ vựng", "Hỏi một câu", "", List.of(), "", "", "", ""), lesson);
        assertFalse(lesson.hasAllFields());
    }

    @Test
    void keepsOnlyTheFirstThreeExpressionsAndSupportsThePlainLabel() throws Exception {
        var days = parser.parse(fixture()).days();

        assertEquals(List.of("Một", "Hai", "Ba"), days.get(2).lesson().expressions());
        assertEquals(List.of("Sáng nay", "Chiều mai"), days.get(3).lesson().expressions());
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4})
    void rejectsDuplicateOrMissingDayNumbers(int number) throws Exception {
        String html = fixtureHtml().replace("\"n\":3", "\"n\":" + number);

        var error = assertThrows(IllegalArgumentException.class, () -> parser.parseHtml(html));
        assertEquals("Day numbers must start at 1 and be consecutive", error.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"2026-11-17", "2026-11-19"})
    void rejectsDuplicateOrMissingCalendarDates(String date) throws Exception {
        String html = fixtureHtml().replace("2026-11-18", date);

        var error = assertThrows(IllegalArgumentException.class, () -> parser.parseHtml(html));
        assertEquals("Dates must be consecutive in source order", error.getMessage());
    }

    @Test
    void rejectsMissingDataScriptEvenWithADecoy() {
        String html = """
                <!-- <script id="data">{}</script> -->
                <script data-id="data">const sample = 42;</script>
                """;
        var error = assertThrows(IllegalArgumentException.class, () -> parser.parseHtml(html));
        assertEquals("Missing script id=data", error.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"{broken", "{\"key\":\"speaking\"} []", "{\"days\":[],\"days\":[]}"})
    void rejectsMalformedOrAmbiguousJsonWithoutEchoingIt(String json) {
        String html = "<script id='data'>" + json + "</script>";

        var error = assertThrows(IllegalArgumentException.class, () -> parser.parseHtml(html));
        assertEquals("Invalid JSON in script id=data", error.getMessage());
    }

    private static Path fixture() throws URISyntaxException {
        return Path.of(RoadmapParserTest.class.getResource("/roadmap-fixture.html").toURI());
    }

    private static String fixtureHtml() throws IOException, URISyntaxException {
        return Files.readString(fixture(), StandardCharsets.UTF_8);
    }
}
