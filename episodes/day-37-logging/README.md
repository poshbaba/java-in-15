# Day 37 — Logging with SLF4J

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Logging with SLF4J in 15 Minutes | Day 37  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Use log levels and parameterized messages.
- Inspect both logging dependencies and identify the runtime provider.
- Run the approved health message and locate stderr.
- Add the blocked review message using warn and placeholders.

## Prerequisites and continuity

Previous lesson: **Java Records**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** This is logging practice, not centralized observability or log aggregation.

## Detailed episode breakdown

| Section | Planned time | Purpose |
|---|---|---|
| Hook | 00:00–00:30 | Show the concrete result |
| Concept | 00:30–03:00 | Explain the named concept |
| Demonstration | 03:00–09:00 | Execute or trace the supplied demo |
| Guided challenge | 09:00–12:00 | Explain the task and hints; invite the viewer to pause |
| Solution | 12:00–14:00 | Compare behavior with acceptance criteria |
| Recap and closing | 14:00–15:00 | Recap, Build with Posh closing, and next lesson |

These are recording targets. No audio duration, synchronized deck or rendered video is claimed at this written stage.

## Lesson explanation

SLF4J is a logging API. A logging provider must also be available at runtime; this package supplies slf4j-simple. An info message records a normal approved decision, while a warn message draws attention to a blocked review outcome. Placeholder arguments keep values separate from the message pattern.

The application's stdout contains Logging complete. Log messages go to stderr with provider formatting. Timestamps and thread labels are not stable expected output, so checks focus on the message, level and values. Log only the facts needed to diagnose behavior; passwords and tokens never belong in a log.

## Demonstration walkthrough

1. Inspect both logging dependencies and identify the runtime provider.
2. Run the approved health message and locate stderr.
3. Add the blocked review message using warn and placeholders.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
Logging complete
```

## Student challenge

Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line.

- Approved decision uses INFO.
- Review decision uses WARN.
- Values appear through placeholders; no secret values are logged.

## Common mistake

Adding only slf4j-api and assuming it includes a logging implementation.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Your First Spring Boot Application**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/test/java/ProgramTest.java](demo/src/test/java/ProgramTest.java)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/test/java/ProgramTest.java](solution/src/test/java/ProgramTest.java)

## References

- [Primary documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Shared reference list](../../REFERENCES.md)
