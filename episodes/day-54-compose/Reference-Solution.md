# Day 54 reference solution

## Required result

Prove application data remains after containers are recreated with the same Compose project and volume.

## Walkthrough

1. Read both service definitions and their network names.
2. Start the stack and register an application.
3. Run down without -v, recreate the stack, and retrieve the record.

## Acceptance checklist

- Both services become healthy.
- A saved record remains after down/up.
- The persistence test never uses down -v.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Using localhost as the database host from inside the API container.

## Scope

Local multi-container operation only. AWS networking begins on Day 55.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

## Worked exercise

[Persistence-Exercise.sh](solution/Persistence-Exercise.sh)
