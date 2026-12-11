# Day 42 reference solution

## Required result

Implement the environment filter while retaining unfiltered listing when the query parameter is absent.

## Walkthrough

1. Request application 1 and an unknown identifier.
2. Request the full application collection.
3. Add the environment condition and compare QA with unmatched STG.

## Acceptance checklist

- QA returns booking-api only.
- STG returns [].
- An unknown id remains 404.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Returning 404 for every empty filtered collection.

## Scope

A prepared in-memory inventory only; registration and persistent state are not introduced here.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
