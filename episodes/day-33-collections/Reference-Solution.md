# Day 33 reference solution

## Required result

Use a Set of application names to accept the first booking-api registration and report the second as a duplicate.

## Walkthrough

1. Predict the application list and unique environment set.
2. Look up booking-api by its map key.
3. Compare replacing a map entry with testing the boolean returned by Set.add.

## Acceptance checklist

- First registration returns true.
- Duplicate registration returns false.
- No second booking-api membership entry appears.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Assuming Map.put rejects an existing key; it replaces the value.

## Scope

Set uniqueness uses String values here. Custom object equality and concurrent collections are deferred.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
