# Day 49 reference solution

## Required result

Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected.

## Walkthrough

1. Trace request DTO → service → repository → entity/table.
2. Register an application and verify its row.
3. Restart the application using the same database and retrieve the saved record.

## Acceptance checklist

- Registered application remains after restart.
- Duplicate name returns 409.
- Health checks include a database query.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Using create-drop schema settings and then expecting rows to survive shutdown.

## Scope

JPA basics and persistence only. Query optimization, migrations and production database administration are deferred.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
