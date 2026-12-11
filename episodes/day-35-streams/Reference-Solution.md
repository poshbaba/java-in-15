# Day 35 reference solution

## Required result

Collect only names of healthy PROD applications. Keep the source collection unchanged.

## Walkthrough

1. Identify the source list, intermediate filters, and terminal toList.
2. Predict the selected names and source size.
3. Test a filter that matches nothing and distinguish an empty result from an exception.

## Acceptance checklist

- Selected names are [booking-api].
- Original size remains 3.
- An unmatched environment yields an empty list.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Expecting filter to mutate the original list or expecting a pipeline without a terminal operation to produce the result.

## Scope

Sequential streams only. Parallel streams, collectors, grouping and side effects are outside scope.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
