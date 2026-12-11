# Day 40 reference solution

## Required result

Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record.

## Walkthrough

1. Request /application and inspect the starter JSON.
2. Replace the name-only response with ApplicationSummary.
3. Compare String and integer values in the response.

## Acceptance checklist

- Response is valid JSON with all five summary fields.
- Replica values are numeric.
- Health endpoint continues to work.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Building a JSON-looking String by hand instead of returning structured data.

## Scope

Serialization only. Incoming JSON and persistence follow later.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
