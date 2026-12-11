# Day 31 — Java Packages

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Java Packages in 15 Minutes | Day 31  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Organize classes into packages and use imports.
- Trace Main → Application → SummaryService and predict booking-api -> QA.
- Match each package declaration to its source directory.
- Compile the Maven project and run Main; compare the output before and after the move.

## Prerequisites and continuity

Previous lesson: **Day 30 console Deployment Manager**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Packages and imports only. The model remains a normal class; records arrive on Day 36.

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

A package gives related Java types a namespace. Its declaration is the first source statement, and its path mirrors the directory below src/main/java. An import lets another file use a public type's short name. It does not copy the class or make an inaccessible member public.

The demo keeps Main as the entry point and moves Application and SummaryService into named packages. Main constructs the model and calls the public summary operation. The console result stays the same after organization changes. This lesson reorganizes familiar behavior; it does not introduce a framework.

## Demonstration walkthrough

1. Trace Main → Application → SummaryService and predict booking-api -> QA.
2. Match each package declaration to its source directory.
3. Compile the Maven project and run Main; compare the output before and after the move.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
booking-api -> QA
```

## Student challenge

Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application.

- Environment.java has the matching package declaration.
- Main imports the enum rather than duplicating it.
- Console output remains booking-api -> QA.

## Common mistake

A directory move without changing the package declaration leaves the source organization inconsistent.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Access Across Packages**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/main/java/com/buildwithposh/application/Application.java](demo/src/main/java/com/buildwithposh/application/Application.java)
- [demo/src/main/java/com/buildwithposh/service/SummaryService.java](demo/src/main/java/com/buildwithposh/service/SummaryService.java)
- [demo/src/test/java/ProgramTest.java](demo/src/test/java/ProgramTest.java)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/main/java/com/buildwithposh/application/Application.java](solution/src/main/java/com/buildwithposh/application/Application.java)
- [solution/src/main/java/com/buildwithposh/environment/Environment.java](solution/src/main/java/com/buildwithposh/environment/Environment.java)
- [solution/src/main/java/com/buildwithposh/service/SummaryService.java](solution/src/main/java/com/buildwithposh/service/SummaryService.java)
- [solution/src/test/java/ProgramTest.java](solution/src/test/java/ProgramTest.java)

## References

- [Primary documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Shared reference list](../../REFERENCES.md)
