# AI-Ready Automation Framework (Java) — UI + API + DB + CI

A production-style automation framework you can fork and adapt for enterprise projects.
Designed to be **modular**, **CI-friendly**, and **AI-assist friendly** (clear layers + naming conventions).

## What's inside
- ✅ UI: Selenium 4 + TestNG (Page Objects, driver factory, screenshots on failure)
- ✅ API: RestAssured (reusable client + assertions)
- ✅ DB: JDBC demo using H2 in-memory DB (portable example)
- ✅ Config by environment: `-Denv=local|qa|prod`
- ✅ Parallel-ready TestNG suite
- ✅ Retry analyzer pattern for flaky handling (off by default: `-DretryCount=0`)
- ✅ Structured logging (SLF4J + Logback)
- ✅ GitHub Actions workflow + Jenkinsfile + Dockerfile

## Quick Start
### Requirements
- Java 17
- Maven 3.9+
- Chrome installed (for local UI runs)

### Run all suites
```bash
mvn clean test -Denv=local -Dbrowser=chrome -Dheadless=true -DretryCount=0
```

### Run a single test class
```bash
mvn -Dtest=ApiUsersTest test
```

## Project Structure
```text
src/test/java/com/sunny/framework
  core/                 # base test, driver factory, listeners, retry
  config/               # environment config loader
  ui/pages/             # Page Objects
  ui/tests/             # UI tests
  api/client/           # API client
  api/tests/            # API tests
  db/                   # DB utilities & demo tests
src/test/resources
  config/               # env properties
  logback-test.xml      # logging config
  testng.xml            # suite config
.github/workflows       # CI
```

## Architecture (Mermaid)
```mermaid
flowchart TB
  A[Test Layer (TestNG)] --> B[Abstraction (Pages + API Client)]
  B --> C[Utilities (Driver/Waits/Config/Logging)]
  A --> D[Validation (UI/API/DB)]
  C --> E[CI/CD (GitHub Actions/Jenkins)]
```

## Demo Targets
- UI: https://the-internet.herokuapp.com/login
- API: https://reqres.in/api/users?page=2

## License
MIT
