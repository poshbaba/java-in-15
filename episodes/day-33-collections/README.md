# Day 33 — Choosing Java Collections

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Choosing Java Collections in 15 Minutes | Day 33  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Choose List, Set, or Map for an inventory operation.
- Predict the application list and unique environment set.
- Look up booking-api by its map key.
- Compare replacing a map entry with testing the boolean returned by Set.add.

## Prerequisites and continuity

Previous lesson: **Access Across Packages**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Set uniqueness uses String values here. Custom object equality and concurrent collections are deferred.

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

A List preserves an ordered sequence and can contain duplicates. A Set represents membership without duplicate values. A Map associates each key with a value. Choose the structure from the operation you need, rather than from which collection name you remember first.

The example uses ArrayList for application order, LinkedHashSet for predictable environment display, and LinkedHashMap for application lookup. Repeatedly adding QA to the set leaves one QA entry. Putting an existing map key replaces its value, so a map alone does not reject a duplicate registration automatically.

## Demonstration walkthrough

1. Predict the application list and unique environment set.
2. Look up booking-api by its map key.
3. Compare replacing a map entry with testing the boolean returned by Set.add.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
Applications: [booking-api, payment-api]
Unique environments: [QA]
Booking environment: QA
```

## Student challenge

Use a Set of application names to accept the first booking-api registration and report the second as a duplicate.

- First registration returns true.
- Duplicate registration returns false.
- No second booking-api membership entry appears.

## Common mistake

Assuming Map.put rejects an existing key; it replaces the value.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Lambdas and Functional Interfaces**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/test/java/ProgramTest.java](demo/src/test/java/ProgramTest.java)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/test/java/ProgramTest.java](solution/src/test/java/ProgramTest.java)

## References

- [Primary documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Shared reference list](../../REFERENCES.md)
