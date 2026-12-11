# Day 34 — Lambdas and Functional Interfaces

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Lambdas and Functional Interfaces in 15 Minutes | Day 34  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Write and apply a Predicate<Application> lambda.
- Read Predicate<Application> and identify the input and boolean result.
- Evaluate selected.test for each application before running.
- Replace the health condition with an environment comparison.

## Prerequisites and continuity

Previous lesson: **Choosing Java Collections**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Introduce only Predicate and expression lambdas needed next. Method references and advanced functional composition are deferred.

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

A functional interface has one abstract operation that a lambda can supply. Predicate<Application> represents a boolean test of an Application. The app parameter is the value supplied when test is called; the expression after the arrow computes the result.

The demo separates a health condition from the calls that apply it. A 95-percent booking application matches, while an 85-percent payment application does not. Changing the predicate changes selection without rewriting the application model. This is an ordinary Java value passed through a familiar method call.

## Demonstration walkthrough

1. Read Predicate<Application> and identify the input and boolean result.
2. Evaluate selected.test for each application before running.
3. Replace the health condition with an environment comparison.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
booking-api: true
payment-api: false
```

## Student challenge

Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects.

- booking-api produces false.
- payment-api produces true.
- Use String.equals for the environment comparison.

## Common mistake

Using assignment or String reference comparison where a boolean content comparison is required.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Java Streams**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/Application.java](demo/src/main/java/Application.java)
- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/test/java/ProgramTest.java](demo/src/test/java/ProgramTest.java)
- [solution/src/main/java/Application.java](solution/src/main/java/Application.java)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/test/java/ProgramTest.java](solution/src/test/java/ProgramTest.java)

## References

- [Primary documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Shared reference list](../../REFERENCES.md)
