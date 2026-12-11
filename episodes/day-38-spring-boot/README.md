# Day 38 — Your First Spring Boot Application

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Your First Spring Boot Application in 15 Minutes | Day 38  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Start a Java 21 Spring Boot application.
- Locate the Boot parent, Java 21 setting and web dependency in pom.xml.
- Start CourseApplication and identify the listening port.
- Change spring.application.name and restart to verify configuration.

## Prerequisites and continuity

Previous lesson: **Logging with SLF4J**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Use the pinned, tested Spring Boot version in the package. REST mapping starts on Day 39.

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

Spring Boot starts an application using a main method and auto-configuration based on its dependencies. The Maven project keeps source and resources in the standard layout. CourseApplication is the entry point, and application.properties gives the application a name and port.

Run the project and read the startup output before changing anything. There is no controller endpoint yet. A 404 at the root path does not mean the application failed to start; it means no handler maps that path. The test starts the application and checks the configured name.

## Demonstration walkthrough

1. Locate the Boot parent, Java 21 setting and web dependency in pom.xml.
2. Start CourseApplication and identify the listening port.
3. Change spring.application.name and restart to verify configuration.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

Application starts; configured name is deployment-manager. Root URL has no custom controller.

## Student challenge

Change the name to build-with-posh-solution and verify the application context reports that value.

- Maven tests pass.
- The configured name matches the solution value.
- The application starts without needing a database.

## Common mistake

Expecting a custom page or /health endpoint before defining a controller.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Your First REST Endpoint**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)
