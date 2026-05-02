# Java Test Automation Framework

A clean portfolio-style Java automation framework demonstrating UI automation, API testing, BDD structure, and CI/CD practices.

This project is designed to show how I structure maintainable, scalable, and reliable automated tests using modern QA engineering principles.

## What This Repository Demonstrates

- Selenium WebDriver UI automation
- Playwright Java UI automation
- REST API testing using RestAssured
- BDD-style tests using Cucumber/Gherkin
- Shared configuration management
- Page Object Model design
- Reusable test utilities
- GitHub Actions CI pipeline
- Flaky test reduction principles

## Tech Stack

| Area | Tooling |
|---|---|
| Language | Java 17 |
| Build Tool | Maven |
| UI Automation | Selenium WebDriver, Playwright Java |
| API Testing | RestAssured |
| Test Runner | JUnit 5 |
| BDD | Cucumber |
| CI/CD | GitHub Actions |

## Project Structure

```text
java-test-automation-framework/
  src/test/java/com/prashanth/framework/
    api/              REST API tests
    bdd/steps/        Cucumber step definitions
    config/           Configuration handling
    core/             Shared base classes/utilities
    pages/            Page Object classes
    playwright/       Playwright UI tests
    selenium/         Selenium UI tests
  src/test/resources/
    features/         Gherkin feature files
  docs/               Architecture and strategy notes
  .github/workflows/  CI pipeline
```

## Design Principles

This framework follows:

- Single Responsibility Principle
- Clear separation between test logic and page interaction logic
- Reusable components and utilities
- Stable locator strategy
- API-first validation where appropriate
- Readable and maintainable test design

## How to Run

### Prerequisites

- Java 17+
- Maven

### Run all tests

```bash
mvn clean test
```

### Run Selenium tests only

```bash
mvn test -Dgroups=selenium
```

### Run API tests only

```bash
mvn test -Dgroups=api
```

### Run Playwright tests only

```bash
mvn test -Dgroups=playwright
```

## Notes

The sample tests use public demo endpoints/pages where possible. In a real client project, these would be connected to test environments, test data, CI quality gates, reporting, and environment-specific configuration.

## Why This Matters

Good automation is not just about writing tests. It is about building a reliable feedback system that helps teams release software with confidence.

This project demonstrates how I approach automation framework design with maintainability, stability, and long-term scalability in mind.
