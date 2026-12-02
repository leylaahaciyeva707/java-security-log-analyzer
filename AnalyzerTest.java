package com.leyla.securitylog;

import java.util.*;

public final class AnalyzerTest {
    public static void main(String[] args) {
        AuthEvent a = LogParser.parse("2026-12-02T10:00:00Z FAILED username=admin ip=203.0.113.10");
        AuthEvent b = LogParser.parse("2026-12-02T10:01:00Z FAILED username=root ip=203.0.113.10");
        AuthEvent c = LogParser.parse("2026-12-02T10:02:00Z SUCCESS username=analyst ip=198.51.100.7");
        if (a == null || b == null || c == null) throw new AssertionError("valid line rejected");
        if (LogParser.parse("broken line") != null) throw new AssertionError("malformed line accepted");
        List<String> alerts = Analyzer.alerts(List.of(a, b, c), 2);
        if (alerts.size() != 1 || !alerts.get(0).contains("2 failed")) throw new AssertionError("alert mismatch");
        System.out.println("All Java analyzer tests passed.");
    }
}
