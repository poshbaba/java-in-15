# Day 48 reference solution

## Required result

Select only QA applications after the same setup and update statements.

## Walkthrough

1. Inspect the table constraints before inserting rows.
2. Run the demo and observe the updated payment count.
3. Add WHERE environment=QA and verify the narrower result.

## Acceptance checklist

- Only booking-api | QA | 20 | 19 is printed.
- Duplicate primary keys are rejected.
- Zero totals and healthy counts above total are rejected.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Running the DROP TABLE exercise against a database that contains real work.

## Scope

Use only the supplied disposable table/database. Database installation is prerequisite setup.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
