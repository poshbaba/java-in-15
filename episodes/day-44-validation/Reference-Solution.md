# Day 44 reference solution

## Required result

Restore the constraints so valid input is accepted and each supplied invalid input is rejected.

## Walkthrough

1. Compare the DTO components with a valid request.
2. Add individual constraints and the cross-field assertion.
3. Send blank-name, zero-total and healthy-greater-than-total requests.

## Acceptance checklist

- Valid registration returns 201.
- Blank name and zero total return 400.
- Healthy count greater than total returns 400.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Adding annotations without Valid on the controller parameter.

## Scope

Boundary validation only. Consistent custom error-body formatting arrives on Day 47.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
