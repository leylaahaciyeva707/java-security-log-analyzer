package com.leyla.securitylog;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2) {
            System.err.println("Usage: java -cp out com.leyla.securitylog.Main <logfile> [threshold]");
            System.exit(2);
        }

        int threshold = 5;
        if (args.length == 2) {
            try {
                threshold = Integer.parseInt(args[1]);
            } catch (NumberFormatException ex) {
                System.err.println("Error: threshold must be a positive integer.");
                System.exit(2);
            }
        }
        if (threshold < 1) {
            System.err.println("Error: threshold must be at least 1.");
            System.exit(2);
        }

        Path logPath = Path.of(args[0]);
        try {
            List<AuthEvent> events = new ArrayList<>();
            for (String line : Files.readAllLines(logPath)) {
                AuthEvent event = LogParser.parse(line);
                if (event != null) {
                    events.add(event);
                }
            }

            long failed = events.stream().filter(e -> "FAILED".equals(e.outcome())).count();
            long success = events.size() - failed;

            System.out.println("JAVA SECURITY LOG ANALYZER");
            System.out.println("Parsed events: " + events.size());
            System.out.println("Failed logins: " + failed);
            System.out.println("Successful logins: " + success);
            System.out.println("ALERTS");

            List<String> alerts = Analyzer.alerts(events, threshold);
            if (alerts.isEmpty()) {
                System.out.println("No threshold alerts.");
            } else {
                alerts.forEach(System.out::println);
            }
        } catch (IOException ex) {
            System.err.println("Unable to read log file: " + ex.getMessage());
            System.exit(2);
        }
    }
}
