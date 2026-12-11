# Day 58 reference solution

## Required result

Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check.

## Walkthrough

1. Trace the ordered stages in pipeline.json.
2. Insert a simulated failure before publication and stop later stages.
3. Explain how commit, workflow run and image digest identify the release.

## Acceptance checklist

- No deployment follows failed tests.
- An unsuccessful health/revision check fails the release.
- Artifact identity reaches the deployment stage.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Treating automation as proof of correctness without a meaningful verification gate.

## Scope

Pipeline design only. Actual GitHub execution begins with the next lesson.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).

## Worked exercise

[Failure-Gate-Worksheet.md](solution/Failure-Gate-Worksheet.md)
