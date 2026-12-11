# Day 39 reference solution

## Required result

Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh.

## Walkthrough

1. Read the annotations and map GET /health to health().
2. Call the running server with curl and inspect status and body.
3. Request a missing route, then add /welcome in the solution.

## Acceptance checklist

- GET /health remains 200 with UP.
- GET /welcome is 200 with the exact welcome message.
- No database or deployment operation is invoked.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Running curl before the application has started, or requesting an unmapped path.

## Scope

String responses only. JSON response structure begins on Day 40.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
