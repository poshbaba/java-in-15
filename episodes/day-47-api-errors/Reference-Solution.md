# Day 47 reference solution

## Required result

Return code CONFLICT for duplicate-name failures while preserving the other response contracts.

## Walkthrough

1. Request an unknown application and inspect NOT_FOUND.
2. Submit malformed JSON and inspect INVALID_REQUEST.
3. Register a duplicate and give its 409 response a stable CONFLICT code.

## Acceptance checklist

- Missing resource is 404 with NOT_FOUND.
- Malformed/invalid input is 400 with INVALID_REQUEST.
- Duplicate is 409 with CONFLICT.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Catching every Exception and returning 200, which hides failure from the client.

## Scope

Expected API failures only. Do not expose stack traces or database internals in response messages.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
