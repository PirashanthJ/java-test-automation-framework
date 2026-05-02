# Framework Architecture

This sample framework is structured to keep tests readable, maintainable, and scalable.

## Key Principles

- Tests should describe behaviour, not implementation details.
- Page interaction logic should live outside test classes.
- API validation should be used where it gives faster and more reliable feedback than UI validation.
- Configuration should be environment-driven.
- CI should provide fast, reliable feedback.

## Layers

### Test Layer

Contains high-level test scenarios and assertions.

### Page Layer

Contains UI interaction logic and locators.

### Core Layer

Contains browser setup, teardown, and reusable utilities.

### API Layer

Contains REST request and response validation.

### BDD Layer

Contains Gherkin scenarios and step definitions for business-readable workflows.

## Why This Structure Works

This structure reduces duplication, improves readability, and makes the framework easier to extend as the application grows.
