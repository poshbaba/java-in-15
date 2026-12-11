# Day 43 reference solution

## Required result

POST a second application with distinct supplied values and verify a 201 response containing those values.

## Walkthrough

1. Inspect the Registration record and matching JSON fields.
2. POST the sample with Content-Type application/json.
3. Change the name and count and inspect the returned summary.

## Acceptance checklist

- Response status is 201.
- The submitted values appear in the returned summary.
- The exercise does not claim that GET lookup or persistence is available.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Confusing a successful JSON-to-Java conversion with business validation.

## Scope

Transport binding only. Validation begins on Day 44; storage behavior follows.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
