package com.leyla.securitylog;

import java.net.InetAddress;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LogParser {
    private static final Pattern LINE = Pattern.compile(
        "^(\\S+)\\s+(FAILED|SUCCESS)\\s+username=([^\\s]+)\\s+ip=([^\\s]+)$"
    );
    private LogParser() {}

    public static AuthEvent parse(String line) {
        Matcher matcher = LINE.matcher(line.trim());
        if (!matcher.matches()) return null;
        String ip = matcher.group(4);
        try {
            // Reject hostnames: only accept literal IPv4/IPv6 notation.
            if (!ip.matches("[0-9a-fA-F:.]+")) return null;
            String normalized = InetAddress.getByName(ip).getHostAddress();
            return new AuthEvent(matcher.group(1), matcher.group(2),
                matcher.group(3), normalized);
        } catch (Exception ignored) {
            return null;
        }
    }
}
