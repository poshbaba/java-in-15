# Day 52 reference solution

## Required result

Build the checkpoint image and verify the health route using the supplied runtime configuration.

## Walkthrough

1. Package the tested checkpoint and locate the JAR.
2. Build the image using the project directory as context.
3. Run it against the prepared PostgreSQL fixture and inspect health.

## Acceptance checklist

- Tests succeed before docker build.
- The image contains the JAR and compiled probe.
- The non-root Java process starts and health returns UP.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Copying target/*.jar when multiple JARs exist, or building from the wrong directory.

## Scope

A runtime image build only. Multi-stage optimization and image signing are future extensions.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
