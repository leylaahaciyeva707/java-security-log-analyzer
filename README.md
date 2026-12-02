# Java Security Log Analyzer

**A dependency-free Java 17 CLI for offline authentication-log triage.**

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk&logoColor=white) ![Blue Team](https://img.shields.io/badge/Focus-Blue%20Team-167D5A) ![License](https://img.shields.io/badge/License-MIT-blue)

## Overview
Reads structured authentication events, validates source IP addresses, summarizes successful and failed logins, and highlights sources reaching a configurable failed-login threshold. It analyzes local files only; it does not connect to remote systems.

## Features
- Parses FAILED and SUCCESS authentication records
- Validates IPv4 and IPv6 addresses
- Groups failed attempts by source IP
- Configurable alert threshold and malformed-record handling
- Dependency-free self-contained test harness

## Example input
```text
2026-12-02T10:00:00Z FAILED username=admin ip=203.0.113.10
2026-12-02T10:01:00Z SUCCESS username=analyst ip=198.51.100.7
```

These are reserved documentation addresses.

## Build and run
```bash
javac *.java
java Main auth.log 3
```

## Tests
```bash
javac *.java
java AnalyzerTest
```

Requires JDK 17+. Source files are stored in the repository root.

## Responsible use
Analyze only log files you are authorized to access. Alerts are investigation leads, not proof of compromise.

## License
MIT. See LICENSE.