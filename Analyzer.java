package com.leyla.securitylog;

import java.util.*;

public final class Analyzer {
    private Analyzer() {}

    public static Map<String, Integer> failedByIp(List<AuthEvent> events) {
        Map<String, Integer> counts = new TreeMap<>();
        for (AuthEvent event : events) {
            if ("FAILED".equals(event.outcome())) {
                counts.merge(event.sourceIp(), 1, Integer::sum);
            }
        }
        return counts;
    }

    public static List<String> alerts(List<AuthEvent> events, int threshold) {
        if (threshold < 1) throw new IllegalArgumentException("threshold must be at least 1");
        List<String> alerts = new ArrayList<>();
        failedByIp(events).forEach((ip, count) -> {
            if (count >= threshold) alerts.add(ip + " : " + count + " failed attempts");
        });
        return alerts;
    }
}
