# Day 45 reference solution

## Required result

Place duplicate detection in ApplicationService and reject BOOKING-API after booking-api has been registered.

## Walkthrough

1. Trace controller → ApplicationService → in-memory inventory.
2. Register and retrieve one application.
3. Attempt the uppercase equivalent of an existing name and add duplicate detection.

## Acceptance checklist

- First registration returns 201.
- Canonical duplicate returns 409.
- Listing and id lookup retain the original record.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Checking duplicates only in the controller or silently replacing an existing entry.

## Scope

Service responsibilities only. Spring-managed constructor injection is Day 46; database uniqueness is Day 49.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
