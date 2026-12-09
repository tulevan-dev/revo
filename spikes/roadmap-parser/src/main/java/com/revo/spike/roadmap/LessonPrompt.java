package com.revo.spike.roadmap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

record LessonPrompt(
        String topic,
        String goal,
        String recallFromEarlier,
        List<String> expressions,
        String grammarFocus,
        String rolePlay,
        String interviewQuestion,
        String successCriteria) {
    private static final Pattern FIELD_LINE = Pattern.compile(
            "(?m)^\\h*(Topic|Goal|Recall from earlier|Expressions|Grammar focus|Role-play|Interview question|Success criteria)"
                    + "(?:\\h+\\(max 3\\))?\\h*:\\h*(.*)$");

    static LessonPrompt parse(String prompt) {
        Map<String, String> values = new HashMap<>();
        var fields = FIELD_LINE.matcher(prompt);
        while (fields.find()) {
            values.putIfAbsent(fields.group(1), fields.group(2).strip());
        }
        List<String> expressions = Arrays.stream(values.getOrDefault("Expressions", "").split("\\|"))
                .map(String::strip)
                .filter(value -> !value.isEmpty())
                .limit(3)
                .toList();
        return new LessonPrompt(
                values.getOrDefault("Topic", ""),
                values.getOrDefault("Goal", ""),
                values.getOrDefault("Recall from earlier", ""),
                expressions,
                values.getOrDefault("Grammar focus", ""),
                values.getOrDefault("Role-play", ""),
                values.getOrDefault("Interview question", ""),
                values.getOrDefault("Success criteria", ""));
    }

    boolean hasAllFields() {
        return !topic.isEmpty() && !goal.isEmpty() && !recallFromEarlier.isEmpty() && !expressions.isEmpty()
                && !grammarFocus.isEmpty() && !rolePlay.isEmpty() && !interviewQuestion.isEmpty()
                && !successCriteria.isEmpty();
    }
}
