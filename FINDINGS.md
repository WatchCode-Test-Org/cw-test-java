# Planted findings: cw-test-java

73 findings were put in this repo on purpose. CodeWatch should report every one of them. Same data for scripts: `expected-findings.json`.

| Type | Planted |
|---|---|
| SAST | 8 |
| SCA | 4 |
| CBOM | 17 |
| AI-BOM | 17 |
| IaC | 16 |
| Secrets | 11 |

## SAST: flaws in the code

| # | CWE | Finding | Location |
|---|---|---|---|
| sast-01 | CWE-89 | SQL injection | `qa-fixtures/sast/VulnerableController.java:18` |
| sast-02 | CWE-78 | OS command injection | `qa-fixtures/sast/VulnerableController.java:22` |
| sast-03 | CWE-22 | Path traversal | `qa-fixtures/sast/VulnerableController.java:23` |
| sast-04 | CWE-79 | Reflected XSS | `qa-fixtures/sast/VulnerableController.java:25` |
| sast-05 | CWE-601 | Open redirect | `qa-fixtures/sast/VulnerableController.java:26` |
| sast-06 | CWE-502 | Unsafe deserialization | `qa-fixtures/sast/VulnerableController.java:32` |
| sast-07 | CWE-611 | XML external entities | `qa-fixtures/sast/VulnerableController.java:33` |
| sast-08 | CWE-330 | Predictable random token | `qa-fixtures/sast/VulnerableController.java:34` |

## SCA: vulnerable dependencies

| # | Package | CVE | Location |
|---|---|---|---|
| sca-01 | log4j-core 2.14.1 | CVE-2021-44228 | `qa-fixtures/deps/pom.xml` |
| sca-02 | commons-text 1.9 | CVE-2022-42889 | `qa-fixtures/deps/pom.xml` |
| sca-03 | commons-collections 3.2.1 | CVE-2015-7501 | `qa-fixtures/deps/pom.xml` |
| sca-04 | jackson-databind 2.9.8 | CVE-2019-12384 | `qa-fixtures/deps/pom.xml` |

## CBOM: cryptography in use

| # | Asset | Location |
|---|---|---|
| cbom-01 | AES-256 | `qa-fixtures/crypto/CryptoUse.java:9` |
| cbom-02 | AES-256-GCM | `qa-fixtures/crypto/CryptoUse.java:12` |
| cbom-03 | DES-ECB | `qa-fixtures/crypto/CryptoUse.java:18` |
| cbom-04 | 3DES-CBC | `qa-fixtures/crypto/CryptoUse.java:19` |
| cbom-05 | AES-ECB | `qa-fixtures/crypto/CryptoUse.java:20` |
| cbom-06 | MD5 | `qa-fixtures/crypto/CryptoUse.java:21` |
| cbom-07 | SHA-1 | `qa-fixtures/crypto/CryptoUse.java:22` |
| cbom-08 | RSA-1024 | `qa-fixtures/crypto/CryptoUse.java:23` |
| cbom-09 | EC-P-256 | `qa-fixtures/crypto/CryptoUse.java:28` |
| cbom-10 | RSA-PKCS1v1.5-SHA-256 | `qa-fixtures/crypto/CryptoUse.java:30` |
| cbom-11 | HMAC-SHA-256 | `qa-fixtures/crypto/CryptoUse.java:31` |
| cbom-12 | PBKDF2-SHA-256 | `qa-fixtures/crypto/CryptoUse.java:32` |
| cbom-13 | RSA-2048 certificate | `qa-fixtures/crypto/certs/server.crt` |
| cbom-14 | RSA-1024 certificate signed with SHA-1 | `qa-fixtures/crypto/certs/weak.crt` |
| cbom-15 | RSA-2048 private key | `qa-fixtures/crypto/certs/server.key` |
| cbom-16 | RSA-1024 private key | `qa-fixtures/crypto/certs/weak.key` |
| cbom-17 | EC-P-256 private key | `qa-fixtures/crypto/certs/ec.key` |

## AI-BOM: AI in use

| # | Kind | Asset | Location |
|---|---|---|---|
| aibom-01 | Model | gpt-4o-mini | `qa-fixtures/ai/AiUse.java:20` |
| aibom-02 | Model | text-embedding-3-small | `qa-fixtures/ai/AiUse.java:24` |
| aibom-03 | Model | llama3.1:8b | `qa-fixtures/ai/AiUse.java:28` |
| aibom-04 | Model | claude-sonnet-4-5 | `qa-fixtures/ai/AiUse.java:33` |
| aibom-05 | Model | amazon.titan-text-express-v1 | `qa-fixtures/ai/AiUse.java:38` |
| aibom-06 | Model | tiny-qa.gguf | `qa-fixtures/ai/models/tiny-qa.gguf` |
| aibom-07 | AI service | Anthropic API | `qa-fixtures/ai/AiUse.java:4` |
| aibom-08 | AI service | Ollama | `qa-fixtures/ai/AiUse.java:7` |
| aibom-09 | AI service | OpenAI API | `qa-fixtures/ai/AiUse.java:8` |
| aibom-10 | AI service | Amazon Bedrock | `qa-fixtures/ai/AiUse.java:12` |
| aibom-11 | AI service | Mistral AI API | `qa-fixtures/ai/AiUse.java:42` |
| aibom-12 | Library | com.anthropic:anthropic-java 2.10.0 | `qa-fixtures/ai/AiUse.java:4` |
| aibom-13 | Library | dev.langchain4j:langchain4j-ollama 1.8.0 | `qa-fixtures/ai/AiUse.java:7` |
| aibom-14 | Library | dev.langchain4j:langchain4j-open-ai 1.8.0 | `qa-fixtures/ai/AiUse.java:8` |
| aibom-15 | Library | software.amazon.awssdk:bedrockruntime 2.37.0 | `qa-fixtures/ai/AiUse.java:12` |
| aibom-16 | MCP server | @modelcontextprotocol/server-github | `qa-fixtures/ai/.mcp.json:3` |
| aibom-17 | MCP server | docs | `qa-fixtures/ai/.mcp.json:8` |

## IaC: misconfigurations

| # | CodeWatch rule | Finding | Location |
|---|---|---|---|
| iac-01 | CW-IAC-AWS-24 | SSH open to the internet | `qa-fixtures/iac/main.tf:2` |
| iac-02 | CW-IAC-AWS-20 | Public S3 bucket | `qa-fixtures/iac/main.tf:12` |
| iac-03 | CW-IAC-AWS-17 | Publicly accessible database | `qa-fixtures/iac/main.tf:21` |
| iac-04 | CW-IAC-AWS-16 | Unencrypted database | `qa-fixtures/iac/main.tf:21` |
| iac-05 | CW-IAC-AWS-3 | Unencrypted volume | `qa-fixtures/iac/main.tf:29` |
| iac-06 | CW-IAC-AWS-62 | IAM policy allows everything | `qa-fixtures/iac/main.tf:35` |
| iac-07 | CW-IAC-K8S-16 | Privileged container | `qa-fixtures/iac/deployment.yaml:2` |
| iac-08 | CW-IAC-K8S-17 | Shares the host PID namespace | `qa-fixtures/iac/deployment.yaml:2` |
| iac-09 | CW-IAC-K8S-19 | Shares the host network | `qa-fixtures/iac/deployment.yaml:2` |
| iac-10 | CW-IAC-K8S-20 | Privilege escalation allowed | `qa-fixtures/iac/deployment.yaml:2` |
| iac-11 | CW-IAC-K8S-23 | Container runs as root | `qa-fixtures/iac/deployment.yaml:2` |
| iac-12 | CW-IAC-K8S-14 | Image uses the latest tag | `qa-fixtures/iac/deployment.yaml:2` |
| iac-13 | CW-IAC-DOCKER-7 | Base image uses the latest tag | `qa-fixtures/iac/Dockerfile:2` |
| iac-14 | CW-IAC-DOCKER-4 | ADD instead of COPY | `qa-fixtures/iac/Dockerfile:3` |
| iac-15 | CW-IAC-DOCKER-1 | SSH port exposed | `qa-fixtures/iac/Dockerfile:4` |
| iac-16 | CW-IAC-DOCKER-3 | Image runs as root | `qa-fixtures/iac/Dockerfile:1` |

## Secrets (all fake)

| # | Finding | Where | Location |
|---|---|---|---|
| secrets-01 | AWS access key ID | Current files | `qa-fixtures/secrets/app.env:2` |
| secrets-02 | AWS secret access key | Current files | `qa-fixtures/secrets/app.env:3` |
| secrets-03 | GitHub token | Current files | `qa-fixtures/secrets/app.env:4` |
| secrets-04 | Stripe key | Current files | `qa-fixtures/secrets/app.env:5` |
| secrets-05 | Slack webhook | Current files | `qa-fixtures/secrets/settings.yaml:2` |
| secrets-06 | Generic API key | Current files | `qa-fixtures/secrets/settings.yaml:3` |
| secrets-07 | Database password in a connection URL | Current files | `qa-fixtures/secrets/settings.yaml:4` |
| secrets-08 | Private key file | Current files | `qa-fixtures/crypto/certs/server.key:1` |
| secrets-09 | Private key file | Current files | `qa-fixtures/crypto/certs/weak.key:1` |
| secrets-10 | Private key file | Current files | `qa-fixtures/crypto/certs/ec.key:1` |
| secrets-11 | GitLab token, deleted but still in Git history | Git history only | `qa-fixtures/secrets/old-deploy.env:1` |

## Must not be reported

Safe code next to the flaws. A finding here is a false positive.

- `qa-fixtures/sast/VulnerableController.java:42`: Parameterized query (not CWE-89)
- `qa-fixtures/secrets/app.env:6`: Placeholder, not a secret
- `qa-fixtures/ai/AiUse.java:16`: Model name in a comment (not AI)
- `qa-fixtures/ai/AiUse.java:17`: A printer model, not an AI model (not AI)

## What else a scan shows

- One planted file can trigger more than one rule. The IaC files, for example, also trigger best-practice checks that are not listed here.
- A vulnerable package usually has more CVEs than the one listed.
- The rest of the code comes from https://github.com/OWASP-Benchmark/BenchmarkJava and has its own flaws. They are not planted by us and not listed here.
- `expectedresults-1.2.csv` is the upstream answer key: 2740 cases, 1415 real flaws and 1325 safe ones.
