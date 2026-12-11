# Day 51 reference solution

## Required result

Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process.

## Walkthrough

1. Inspect the prepared image and startup command.
2. Run the API using the supplied network and database fixture.
3. Reach the same container port through another host port.

## Acceptance checklist

- Host 8081 reaches container 8080.
- GET /health returns UP.
- Stopping the API container does not delete the database fixture.

The complete reference files are under [solution/](solution/). They are independent of demo/ where this lesson uses an editable Java snapshot. For observation-based labs, the solution is the correct command/configuration and verification sequence rather than a new application implementation.

## Why the common mistake fails

Expecting EXPOSE to publish a host port automatically.

## Scope

The image and database are prepared prerequisites. Dockerfile authoring begins on Day 52.

For source tests and what was actually run, consult [VERIFICATION.md](../../VERIFICATION.md).
