package com.leyla.securitylog;

public record AuthEvent(String timestamp, String outcome, String username, String sourceIp) {}
