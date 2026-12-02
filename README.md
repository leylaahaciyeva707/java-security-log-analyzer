# Java Security Log Analyzer

A dependency-free Java 17 command-line application that analyzes authentication events in a simple, documented log format and flags repeated failed logins by source IP.

## Features
- Parses `FAILED` and `SUCCESS` authentication records
- Validates IPv4 and IPv6 addresses
- Configurable alert threshold
- Summary by source IP
- Clear handling of malformed records
- JUnit-free self-contained test harness to keep the project dependency-free

## Input format
```text
2026-12-02T10:00:00Z FAILED username=admin ip=203.0.113.10
2026-12-02T10:01:00Z SUCCESS username=analyst ip=198.51.100.7
```

## Build and run
```bash
javac -d out src/main/java/com/leyla/securitylog/*.java
java -cp out com.leyla.securitylog.Main examples/auth.log 3
```

## Run tests
```bash
javac -d out src/main/java/com/leyla/securitylog/*.java src/test/java/com/leyla/securitylog/*.java
java -cp out com.leyla.securitylog.AnalyzerTest
```

Only analyze logs you are authorized to access. This project performs offline analysis and does not connect to remote hosts.
