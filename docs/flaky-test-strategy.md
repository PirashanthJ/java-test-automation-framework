# Flaky Test Reduction Strategy

Flaky tests reduce trust in automation and slow down delivery.

## Common Causes

- Static waits
- Unstable selectors
- Poor test data control
- Environment instability
- Overloaded UI-based validation

## Recommended Practices

- Prefer stable locators and accessibility-based selectors.
- Avoid Thread.sleep where possible.
- Use condition-based waits.
- Keep tests independent.
- Validate core business logic at API level where possible.
- Use retry logic carefully and only with root-cause tracking.
- Capture logs, screenshots, traces, and reports in CI.

## Goal

The aim is not just to make tests pass, but to make failures meaningful and actionable.
