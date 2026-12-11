# Day 46 — Constructor Dependency Injection

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Backend Development (Days 31–50)  
**YouTube title:** Constructor Dependency Injection in 15 Minutes | Day 46  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Receive Spring-managed services through constructors.
- Locate Service on the application service and its controller constructor.
- Trace how the controller obtains its required dependency.
- Add the second service/controller pair and call /deployment-status.

## Prerequisites and continuity

Previous lesson: **Spring Boot Services**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Constructor injection only. Bean scopes, profiles and advanced container configuration are deferred.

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

Constructor injection makes required dependencies explicit. Spring creates a service bean and supplies it when constructing the controller. The controller stores the dependency in a final field and uses it for incoming requests.

The demo applies this to ApplicationService. The solution adds DeploymentService and a deployment-status controller as a second example. There is no manual new DeploymentService inside the controller. This is separate from a deployment operation: the status message only confirms that the injected service can be called.

## Demonstration walkthrough

1. Locate Service on the application service and its controller constructor.
2. Trace how the controller obtains its required dependency.
3. Add the second service/controller pair and call /deployment-status.

## Run or inspect

```sh
cd demo
mvn clean test
# Days 49–50: configure PostgreSQL using the root SETUP.md before the next command.
mvn spring-boot:run
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

Injected application service works; solution GET /deployment-status -> 200, body Simulation ready.

## Student challenge

Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor.

- Application routes still work.
- GET /deployment-status returns Simulation ready.
- The controller receives its service rather than constructing it.

## Common mistake

Placing the class outside component scanning or manually constructing a service that needs managed dependencies.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Consistent API Error Responses**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/src/main/java/com/buildwithposh/ApplicationController.java](demo/src/main/java/com/buildwithposh/ApplicationController.java)
- [demo/src/main/java/com/buildwithposh/ApplicationService.java](demo/src/main/java/com/buildwithposh/ApplicationService.java)
- [demo/src/main/java/com/buildwithposh/ApplicationSummary.java](demo/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [demo/src/main/java/com/buildwithposh/CourseApplication.java](demo/src/main/java/com/buildwithposh/CourseApplication.java)
- [demo/src/main/java/com/buildwithposh/DeploymentController.java](demo/src/main/java/com/buildwithposh/DeploymentController.java)
- [demo/src/main/java/com/buildwithposh/DeploymentService.java](demo/src/main/java/com/buildwithposh/DeploymentService.java)
- [demo/src/main/java/com/buildwithposh/HealthController.java](demo/src/main/java/com/buildwithposh/HealthController.java)
- [demo/src/main/java/com/buildwithposh/Registration.java](demo/src/main/java/com/buildwithposh/Registration.java)
- [demo/src/test/java/com/buildwithposh/ApiTest.java](demo/src/test/java/com/buildwithposh/ApiTest.java)
- [solution/src/main/java/com/buildwithposh/ApplicationController.java](solution/src/main/java/com/buildwithposh/ApplicationController.java)
- [solution/src/main/java/com/buildwithposh/ApplicationService.java](solution/src/main/java/com/buildwithposh/ApplicationService.java)
- [solution/src/main/java/com/buildwithposh/ApplicationSummary.java](solution/src/main/java/com/buildwithposh/ApplicationSummary.java)
- [solution/src/main/java/com/buildwithposh/CourseApplication.java](solution/src/main/java/com/buildwithposh/CourseApplication.java)
- [solution/src/main/java/com/buildwithposh/DeploymentController.java](solution/src/main/java/com/buildwithposh/DeploymentController.java)
- [solution/src/main/java/com/buildwithposh/DeploymentService.java](solution/src/main/java/com/buildwithposh/DeploymentService.java)
- [solution/src/main/java/com/buildwithposh/HealthController.java](solution/src/main/java/com/buildwithposh/HealthController.java)
- [solution/src/main/java/com/buildwithposh/Registration.java](solution/src/main/java/com/buildwithposh/Registration.java)
- [solution/src/test/java/com/buildwithposh/ApiTest.java](solution/src/test/java/com/buildwithposh/ApiTest.java)

## References

- [Primary documentation](https://docs.spring.io/spring-boot/4.2/reference/)
- [Shared reference list](../../REFERENCES.md)
