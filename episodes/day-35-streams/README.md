# Day 35 — Java Streams

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Java Streams in 15 Minutes | Day 35  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Filter and transform a collection without changing its source.
- Identify the source list, intermediate filters, and terminal toList.
- Predict the selected names and source size.
- Test a filter that matches nothing and distinguish an empty result from an exception.

## Prerequisites and continuity

Previous lesson: **Lambdas and Functional Interfaces**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Sequential streams only. Parallel streams, collectors, grouping and side effects are outside scope.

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

A stream pipeline describes processing of a source collection. Filter keeps matching elements, map transforms each selected element, and toList collects the results. The pipeline does not run the terminal collection step merely because filter has been written.

The demo selects applications with health at least 95 and then extracts their names. It prints the source size afterward to show that filtering did not remove source elements. The solution adds a PROD filter. Only booking-api satisfies both the health and environment conditions in the supplied data.

## Demonstration walkthrough

1. Identify the source list, intermediate filters, and terminal toList.
2. Predict the selected names and source size.
3. Test a filter that matches nothing and distinguish an empty result from an exception.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
Selected: [booking-api, payment-api]
Original size: 3
```

## Student challenge

Collect only names of healthy PROD applications. Keep the source collection unchanged.

- Selected names are [booking-api].
- Original size remains 3.
- An unmatched environment yields an empty list.

## Common mistake

Expecting filter to mutate the original list or expecting a pipeline without a terminal operation to produce the result.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Java Records**. Keep the working checkpoint and your challenge answer in separate folders.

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
