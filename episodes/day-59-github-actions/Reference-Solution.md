# Day 59 reference solution

## Required result

Demonstrate one failed build caused by a test and one passing build after correction.

## Walkthrough

1. Read workflow events, permissions and job steps.
2. Run the equivalent Maven command locally.
3. Commit a temporary failing assertion on a branch and inspect the workflow result, then repair it.

## Acceptance checklist

- The failure is caused by an intentional assertion, not missing setup.
- The repaired build passes.
- No AWS credentials are required for this CI job.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Storing the workflow outside .github/workflows and expecting GitHub to discover it.

## Scope

Java CI only. AWS permissions and deployment are confined to Day 60.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

## Worked exercise

[Test-Failure-Exercise.md](solution/Test-Failure-Exercise.md)
