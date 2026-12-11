# Day 32 reference solution

## Required result

Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly.

## Walkthrough

1. Locate Main and DeploymentService in different source packages.
2. Call the public deploy operation and verify its output.
3. Attempt a separate direct helper call, read the access error, then remove that deliberate invalid call.

## Acceptance checklist

- The helper is private.
- The public deploy method still compiles and prints Deploying booking-api.
- The separate negative-access check fails compilation.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Making the whole service package-private also blocks Main from referring to its type.

## Scope

Build on Day 16 encapsulation. Protected access and inheritance design are outside this exercise.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
