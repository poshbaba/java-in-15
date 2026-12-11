# Day 36 — Java Records

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Java Records in 15 Minutes | Day 36  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Define and use immutable data carriers.
- Compare the record declaration with the earlier model boilerplate.
- Read component accessors and compare two equal summaries.
- Create and print a deployment result from existing summary values.

## Prerequisites and continuity

Previous lesson: **Java Streams**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Records carry data. Request validation and transport DTO responsibilities are introduced on Day 44.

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

A record declares a compact data carrier with named components. Java supplies accessors named after those components, value-based equals/hashCode, and a canonical constructor. Access name with name(), not getName(). Component fields cannot be reassigned after construction.

ApplicationSummary carries name, environment and replica information. Two records with equal component values compare equal. The solution adds DeploymentResult for an operation outcome. Records are shallowly immutable: a mutable object stored as a component can still change internally. The supplied components are Strings and primitive values.

## Demonstration walkthrough

1. Compare the record declaration with the earlier model boilerplate.
2. Read component accessors and compare two equal summaries.
3. Create and print a deployment result from existing summary values.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
booking-api -> QA: 19/20
Equal values: true
```

## Student challenge

Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status.

- Use a record declaration with the three named components.
- Output includes booking-api: SUCCESS.
- Record equality is checked using equal component values.

## Common mistake

Assuming a record is automatically suitable as a JPA entity; the persistence lesson uses a separate entity class.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Logging with SLF4J**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/ApplicationSummary.java](demo/src/main/java/ApplicationSummary.java)
- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/test/java/ProgramTest.java](demo/src/test/java/ProgramTest.java)
- [solution/src/main/java/ApplicationSummary.java](solution/src/main/java/ApplicationSummary.java)
- [solution/src/main/java/DeploymentResult.java](solution/src/main/java/DeploymentResult.java)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/test/java/ProgramTest.java](solution/src/test/java/ProgramTest.java)

## References

- [Primary documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Shared reference list](../../REFERENCES.md)
