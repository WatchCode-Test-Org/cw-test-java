# CodeWatch test repo: Java

**Deliberately vulnerable. Never deploy it or copy code from it.** All keys, certificates and credentials are fake.

Based on [OWASP-Benchmark/BenchmarkJava](https://github.com/OWASP-Benchmark/BenchmarkJava) at commit `6fa3c606634d3c3d7127c76782afcb5b01147713`, license GPL-2.0 (the upstream license files are kept).
Changes made on 2026-12-15: CI configuration removed; `qa-fixtures/`, `expected-findings.json` and this file added.

`expected-findings.json` lists what the planted fixtures must produce for SAST, SCA, CBOM, AI-BOM, IaC and Secrets.
