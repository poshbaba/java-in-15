# Day 34 reference solution

## Required result

Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects.

## Walkthrough

1. Read Predicate<Application> and identify the input and boolean result.
2. Evaluate selected.test for each application before running.
3. Replace the health condition with an environment comparison.

## Acceptance checklist

- booking-api produces false.
- payment-api produces true.
- Use String.equals for the environment comparison.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Using assignment or String reference comparison where a boolean content comparison is required.

## Scope

Introduce only Predicate and expression lambdas needed next. Method references and advanced functional composition are deferred.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
