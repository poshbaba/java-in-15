# Day 37 reference solution

## Required result

Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line.

## Walkthrough

1. Inspect both logging dependencies and identify the runtime provider.
2. Run the approved health message and locate stderr.
3. Add the blocked review message using warn and placeholders.

## Acceptance checklist

- Approved decision uses INFO.
- Review decision uses WARN.
- Values appear through placeholders; no secret values are logged.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Adding only slf4j-api and assuming it includes a logging implementation.

## Scope

This is logging practice, not centralized observability or log aggregation.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
