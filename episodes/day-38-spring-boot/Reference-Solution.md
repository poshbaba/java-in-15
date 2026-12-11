# Day 38 reference solution

## Required result

Change the name to build-with-posh-solution and verify the application context reports that value.

## Walkthrough

1. Locate the Boot parent, Java 21 setting and web dependency in pom.xml.
2. Start CourseApplication and identify the listening port.
3. Change spring.application.name and restart to verify configuration.

## Acceptance checklist

- Maven tests pass.
- The configured name matches the solution value.
- The application starts without needing a database.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Expecting a custom page or /health endpoint before defining a controller.

## Scope

Use the pinned, tested Spring Boot version in the package. REST mapping starts on Day 39.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
