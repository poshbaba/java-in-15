# Day 32 — Access Across Packages

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Access Across Packages in 15 Minutes | Day 32  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Apply public and package access across a package boundary.
- Locate Main and DeploymentService in different source packages.
- Call the public deploy operation and verify its output.
- Attempt a separate direct helper call, read the access error, then remove that deliberate invalid call.

## Prerequisites and continuity

Previous lesson: **Java Packages**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Build on Day 16 encapsulation. Protected access and inheritance design are outside this exercise.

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

Access is evaluated at the declaration and the caller. A public type can cross a package boundary; a member without an access modifier has package access. A private helper belongs to its declaring class. Imports never override these rules.

The demo exposes DeploymentService.deploy while keeping formatting inside that service package. The solution tightens the formatting helper to private because no other class needs it. Main still calls deploy successfully. The public behavior is stable even though implementation access becomes narrower.

## Demonstration walkthrough

1. Locate Main and DeploymentService in different source packages.
2. Call the public deploy operation and verify its output.
3. Attempt a separate direct helper call, read the access error, then remove that deliberate invalid call.

## Run or inspect

```sh
cd demo
mvn clean test
mvn -q exec:java -Dexec.mainClass=Main
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

```text
Deploying booking-api
```

## Student challenge

Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly.

- The helper is private.
- The public deploy method still compiles and prints Deploying booking-api.
- The separate negative-access check fails compilation.

## Common mistake

Making the whole service package-private also blocks Main from referring to its type.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Choosing Java Collections**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/Main.java](demo/src/main/java/Main.java)
- [demo/src/main/java/com/buildwithposh/service/DeploymentService.java](demo/src/main/java/com/buildwithposh/service/DeploymentService.java)
- [demo/src/test/java/ProgramTest.java](demo/src/test/java/ProgramTest.java)
- [solution/src/main/java/Main.java](solution/src/main/java/Main.java)
- [solution/src/main/java/com/buildwithposh/service/DeploymentService.java](solution/src/main/java/com/buildwithposh/service/DeploymentService.java)
- [solution/src/test/java/ProgramTest.java](solution/src/test/java/ProgramTest.java)

## References

- [Primary documentation](https://docs.oracle.com/en/java/javase/21/docs/api/)
- [Shared reference list](../../REFERENCES.md)
