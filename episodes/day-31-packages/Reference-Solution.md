# Day 31 reference solution

## Required result

Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application.

## Walkthrough

1. Trace Main → Application → SummaryService and predict booking-api -> QA.
2. Match each package declaration to its source directory.
3. Compile the Maven project and run Main; compare the output before and after the move.

## Acceptance checklist

- Environment.java has the matching package declaration.
- Main imports the enum rather than duplicating it.
- Console output remains booking-api -> QA.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

A directory move without changing the package declaration leaves the source organization inconsistent.

## Scope

Packages and imports only. The model remains a normal class; records arrive on Day 36.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
