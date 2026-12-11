# Day 36 reference solution

## Required result

Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status.

## Walkthrough

1. Compare the record declaration with the earlier model boilerplate.
2. Read component accessors and compare two equal summaries.
3. Create and print a deployment result from existing summary values.

## Acceptance checklist

- Use a record declaration with the three named components.
- Output includes booking-api: SUCCESS.
- Record equality is checked using equal component values.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Assuming a record is automatically suitable as a JPA entity; the persistence lesson uses a separate entity class.

## Scope

Records carry data. Request validation and transport DTO responsibilities are introduced on Day 44.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
