package com.leyla.securitylog;

import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public final class Main {
    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2) {
            System.err.println("Usage: java ... Main <logfile> [threshold]");
            System.exit(1);
        }
        int threshold = args.length == 2 ? Integer.parseInt(args[1]) : 5;
        if (threshold < 1) throw new IllegalArgumentException("threshold must be at least 1");
        try {
            List<AuthEvent> events = new ArrayList<>();
            for (String line : Files.readAllLines(Path.of(args[0]))) {
                AuthEvent event = LogParser.parse(line);
                if (event != null) events.add(event);
            }
            long failed = events.stream().filter(e -> "FAILED".equals(e.outcome())).count();
            long success = events.size() - failed;
            System.out.println("JAVA SECURITY LOG ANALYZER");
            System.out.println("Parsed events: " + events.size());
            System.out.println("Failed logins: " + failed);
            System.out.println("Successful logins: " + success);
            System.out.println("ALERTS");
            List<String> alerts = Analyzer.alerts(events, threshold);
            if (alerts.isEmpty()) System.out.println("No threshold alerts.");
            else alerts.forEach(System.out::println);
        } catch (IOException ex) {
            System.err.println("Unable to read log file: " + ex.getMessage());
            System.exit(2);
        }
    }
}
