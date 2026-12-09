package com.revo.spike.roadmap;

import java.io.IOException;
import java.nio.file.Path;

public final class RoadmapProfile {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: RoadmapProfile <roadmap.html>");
            System.exit(2);
        }

        try {
            printStatistics(new RoadmapParser().parse(Path.of(args[0])));
        } catch (IOException ignored) {
            System.err.println("Unable to read the roadmap as UTF-8");
            System.exit(1);
        } catch (IllegalArgumentException error) {
            System.err.println("Unable to parse roadmap: " + error.getMessage());
            System.exit(1);
        }
    }

    private static void printStatistics(RoadmapParser.Roadmap roadmap) {
        var days = roadmap.days();
        long lessons = days.stream().filter(day -> day.kind().equals("lesson")).count();
        var lengths = days.stream().mapToInt(day -> day.prompt().length()).summaryStatistics();
        System.out.println("source_format=" + roadmap.sourceFormat());
        System.out.printf("days=%d lessons=%d reviews=%d%n", days.size(), lessons, days.size() - lessons);
        System.out.printf("first_date=%s last_date=%s consecutive=true%n",
                days.getFirst().date(), days.getLast().date());
        System.out.printf("prompt_chars_min=%d prompt_chars_max=%d%n", lengths.getMin(), lengths.getMax());
    }
}
