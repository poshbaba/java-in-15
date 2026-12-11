# Day 57 reference solution

## Required result

Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback.

## Walkthrough

1. Inspect the existing task definition and image digest.
2. Deploy a new revision to the prepared lab service.
3. Verify selected revision and container health, then call the API from the trusted workstation.

## Acceptance checklist

- Desired task count is one.
- The selected definition is the intended new revision.
- Container health is HEALTHY.
- The trusted workstation can verify the API.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Reporting success after services-stable when ECS actually rolled back.

## Scope

Manual controlled delivery only. Pipeline automation follows on Days 58–60.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
