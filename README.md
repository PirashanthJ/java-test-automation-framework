# Java QA Automation Framework (Selenium, Playwright, API, BDD)

This repository demonstrates a production-style QA automation framework built using Java. It includes UI automation with Selenium WebDriver and Playwright Java, API testing using RestAssured, and BDD using Cucumber/Gherkin.

The framework is designed for scalability, reliability, and CI/CD integration — reflecting real-world QA automation practices.

---

## 🚀 What This Framework Solves

- Improves regression coverage across UI and API layers  
- Reduces flaky test failures through better test design  
- Enables fast feedback in CI pipelines  
- Supports scalable and maintainable automation  
- Demonstrates clean framework architecture  

---

## 🧠 Key Features

- Selenium WebDriver UI automation  
- Playwright Java UI automation  
- REST API testing using RestAssured  
- Cucumber BDD with Gherkin scenarios  
- Page Object Model design pattern  
- Shared configuration management  
- GitHub Actions CI pipeline  
- Flaky test reduction strategy  

---

## 🔧 Tech Stack

- Java 17  
- Maven  
- Selenium WebDriver  
- Playwright Java  
- RestAssured  
- JUnit 5  
- Cucumber / Gherkin  
- GitHub Actions  

---

## 📁 Project Structure

```text
java-test-automation-framework/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/prashanth/framework/
│       │       ├── api/
│       │       ├── bdd/
│       │       ├── config/
│       │       ├── core/
│       │       ├── pages/
│       │       ├── playwright/
│       │       └── selenium/
│       └── resources/
│           └── features/
├── docs/
└── .github/workflows/
```

## ▶️ How to Run

### Prerequisites

- Java 17+  
- Maven installed  
- Chrome / Chromium browser  

---

### Install dependencies

mvn clean install -DskipTests

---

### Run all tests

mvn clean test

---

### Run specific test groups

mvn test -Dgroups=selenium  
mvn test -Dgroups=playwright  
mvn test -Dgroups=api  

---

## ⚡ Flaky Test Reduction Strategy

Flaky tests reduce trust in automation and slow down delivery.

This framework follows best practices to minimise instability:

- Avoid fixed sleeps where possible  
- Use condition-based waits  
- Use stable locator strategies  
- Keep tests independent and repeatable  
- Validate business logic via API where possible  
- Keep UI tests focused on real user journeys  
- Capture logs and results in CI  

The goal is not just passing tests, but reliable and actionable test results.

---

## 🔄 CI/CD Integration

This framework includes a GitHub Actions pipeline that:

- Checks out the repository  
- Sets up Java environment  
- Restores Maven dependencies  
- Executes automated tests  
- Provides fast feedback on commits and pull requests  

---

## 📊 Example Test Output

Below is a sample representation of how tests are executed and validated across UI, API, and CI/CD layers within this framework.

<img width="1536" height="1024" alt="Example-output-java" src="https://github.com/user-attachments/assets/2fa0ce60-5b35-4745-81a9-a55f7d0376c2" />


This includes:
- Test execution results  
- UI test execution (Playwright/Selenium)  
- API response validation  
- CI/CD pipeline execution  

---

## 📊 Example Use Cases

This framework can be used for:

- UI regression testing  
- API validation and contract checks  
- BDD acceptance testing  
- Cross-browser test automation  
- CI/CD quality gates  
- Automation framework scaling  

---

## 🏢 Real-World Context

This project is a simplified representation of frameworks I have built and worked with in professional environments.

It reflects real-world QA automation practices focused on maintainability, reliability, and scalability rather than simple test scripts.

---

## 📌 Notes

- Sample tests use public demo endpoints and pages  
- In real-world usage, this would integrate with:
  - Test environments  
  - Test data management  
  - Reporting tools  
  - CI quality gates  
  - Parallel execution  
