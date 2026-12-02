<div align="center">

# ☕ Java Security Log Analyzer

**A dependency-free Java 17 command-line tool for authentication-log triage.**

[![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Blue Team](https://img.shields.io/badge/Focus-Blue%20Team%20%7C%20SOC-167D5A)](#)
[![CI](https://github.com/leylaahaciyeva707/java-security-log-analyzer/actions/workflows/tests.yml/badge.svg)](https://github.com/leylaahaciyeva707/java-security-log-analyzer/actions/workflows/tests.yml)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

</div>

---

## Overview

Java Security Log Analyzer is a small offline utility for reviewing structured authentication events. It parses valid records, validates literal IPv4/IPv6 source addresses, summarizes successful and failed events, and highlights source addresses that reach a configurable failed-login threshold.

**Blue Team use case:** perform a quick first-pass review of an exported authentication-event file and identify sources that may deserve further investigation.

> A threshold alert is an investigation lead, not proof of malicious activity or compromise. This project is an educational log-triage utility, not a SIEM replacement.

## Features

- Parses structured `FAILED` and `SUCCESS` authentication records
- Validates and normalizes IPv4 and IPv6 addresses
- Ignores malformed or unsupported records
- Counts failed events by source IP
- Configurable alert threshold (default: 5)
- Prints total parsed, failed, and successful event counts
- Uses only the Java standard library
- Includes a self-contained test harness and GitHub Actions CI

## Input format

Each record must use this format:

```text
TIMESTAMP FAILED|SUCCESS username=USERNAME ip=IP_ADDRESS
```

Example using reserved documentation addresses:

```text
2026-12-02T10:00:00Z FAILED username=admin ip=203.0.113.10
2026-12-02T10:01:00Z FAILED username=root ip=203.0.113.10
2026-12-02T10:02:00Z SUCCESS username=analyst ip=198.51.100.7
```

The parser expects a single non-whitespace token for the timestamp and username. It accepts IP literals rather than hostnames.

## Requirements

- JDK 17 or later
- No third-party dependencies

## Build

Clone the repository and compile the source files into the `out` directory:

```bash
git clone https://github.com/leylaahaciyeva707/java-security-log-analyzer.git
cd java-security-log-analyzer
mkdir -p out
javac -d out *.java
```

## Run

Analyze the included sample file using the default threshold of five:

```bash
java -cp out com.leyla.securitylog.Main auth.log
```

Set a custom threshold:

```bash
java -cp out com.leyla.securitylog.Main auth.log 3
```

## Example output

The included sample file uses documentation-only IP addresses. With a threshold of two, the analyzer reports the repeated source as an alert:

```text
JAVA SECURITY LOG ANALYZER
Parsed events: 3
Failed logins: 2
Successful logins: 1
ALERTS
203.0.113.10 : 2 failed attempts
```

## Run tests

Compile and run the self-contained test harness:

```bash
javac -d out *.java
java -cp out com.leyla.securitylog.AnalyzerTest
```

The tests cover valid and malformed records, event parsing, and threshold-based alert generation. GitHub Actions runs the compilation and test harness on pushes, pull requests, and manual workflow dispatches.

See [workflow results](https://github.com/leylaahaciyeva707/java-security-log-analyzer/actions).

## Project structure

```text
java-security-log-analyzer/
├── .github/
│   └── workflows/
│       └── tests.yml
├── Analyzer.java
├── AnalyzerTest.java
├── AuthEvent.java
├── LogParser.java
├── Main.java
├── auth.log
├── LICENSE
└── README.md
```

All Java source files declare the `com.leyla.securitylog` package. The compile command places the generated class files under `out/`, preserving the package structure.

## Detection workflow

1. Read the supplied local log file.
2. Parse records matching the documented event format.
3. Validate and normalize the source IP address.
4. Count `FAILED` events by source.
5. Compare counts with the configured threshold.
6. Print a summary and any threshold alerts.

## Scope and limitations

- Supports only the documented structured input format; it is not a parser for arbitrary Linux `auth.log` files.
- Does not correlate events over time or identify distributed attacks.
- Does not enrich IP addresses with reputation or geolocation data.
- Does not block addresses, connect to remote hosts, or modify systems.
- A source reaching the threshold may be benign and requires analyst review.

## Responsible use

Analyze only log files you own or are explicitly authorized to access. Use synthetic or sanitized samples when sharing the project. Do not commit credentials, private information, or sensitive production logs.

## Skills demonstrated

`Java 17` · `OOP` · `Regular Expressions` · `IP Validation` · `Log Parsing` · `Blue Team Fundamentals` · `CLI Development` · `Unit Testing` · `GitHub Actions`

## Author

**Leyla Hacıyeva** — Computer Science student interested in cybersecurity, Blue Team operations, and security automation.

- GitHub: [@leylaahaciyeva707](https://github.com/leylaahaciyeva707)

---

<div align="center">

*Practical security learning through small, testable tools.*

</div>
