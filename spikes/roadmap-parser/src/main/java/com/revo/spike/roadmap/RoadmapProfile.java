package com.revo.spike.roadmap;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public final class RoadmapProfile {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: RoadmapProfile <roadmap.html>");
            System.exit(2);
        }

        try {
            printStatistics(new RoadmapParser().parse(Path.of(args[0])));
        } catch (IOException | InvalidPathException ignored) {
            System.err.println("Unable to read the roadmap as UTF-8");
            System.exit(1);
        } catch (IllegalArgumentException error) {
            System.err.println("Unable to parse roadmap: " + error.getMessage());
            System.exit(1);
        }
    }

    private static void printStatistics(RoadmapParser.Roadmap roadmap) {
        var days = roadmap.days();
        var lessons = days.stream().map(RoadmapParser.Day::lesson).filter(Objects::nonNull).toList();
        var lengths = days.stream().mapToInt(day -> day.prompt().length()).summaryStatistics();
        System.out.println("source_format=" + roadmap.sourceFormat());
        System.out.printf("days=%d lessons=%d reviews=%d%n", days.size(), lessons.size(), days.size() - lessons.size());
        System.out.printf("first_date=%s last_date=%s consecutive=true%n",
                days.getFirst().date(), days.getLast().date());
        System.out.printf("prompt_chars_min=%d prompt_chars_max=%d%n", lengths.getMin(), lengths.getMax());
        printCoverage(lessons, "complete_lessons", LessonPrompt::hasAllFields);
        printCoverage(lessons, "topic", lesson -> !lesson.topic().isEmpty());
        printCoverage(lessons, "goal", lesson -> !lesson.goal().isEmpty());
        printCoverage(lessons, "recall_from_earlier", lesson -> !lesson.recallFromEarlier().isEmpty());
        printCoverage(lessons, "expressions", lesson -> !lesson.expressions().isEmpty());
        printCoverage(lessons, "grammar_focus", lesson -> !lesson.grammarFocus().isEmpty());
        printCoverage(lessons, "role_play", lesson -> !lesson.rolePlay().isEmpty());
        printCoverage(lessons, "interview_question", lesson -> !lesson.interviewQuestion().isEmpty());
        printCoverage(lessons, "success_criteria", lesson -> !lesson.successCriteria().isEmpty());
    }

    private static void printCoverage(List<LessonPrompt> lessons, String label, Predicate<LessonPrompt> present) {
        System.out.printf("%s=%d/%d%n", label, lessons.stream().filter(present).count(), lessons.size());
    }
}
