# Day 53 reference solution

## Required result

Repair 8081:8081 to 8081:8080 and document why the request now succeeds.

## Walkthrough

1. Run or trace the labeled broken mapping.
2. Inspect startup logs and the actual listening port.
3. Fix the destination port and repeat the same health request.

## Acceptance checklist

- The broken example terminates with a nonzero exit.
- The solution returns UP on host 8081.
- No database volume is deleted.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Changing the host URL without checking which destination port is published.

## Scope

Lifecycle, logs and port diagnosis only; no orchestration or cloud infrastructure changes.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
