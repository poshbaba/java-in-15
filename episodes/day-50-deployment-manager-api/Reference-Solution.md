# Day 50 reference solution

## Required result

Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases.

## Walkthrough

1. Register booking-api with 19 healthy replicas out of 20.
2. Create and retrieve its deployment result.
3. Repeat with 17 and 15 healthy replicas and verify blocked decisions.

## Acceptance checklist

- All five contracted endpoints work.
- Only Approved produces SUCCESS.
- Application and deployment results remain in PostgreSQL.
- Invalid and missing inputs preserve their error contracts.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Interpreting a persisted SUCCESS simulation as a real cloud deployment.

## Scope

The full API is a controlled teaching checkpoint; authentication and production readiness are outside this course.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
