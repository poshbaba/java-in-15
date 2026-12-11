# Day 52 — Dockerize Spring Boot

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Dockerize Spring Boot in 15 Minutes | Day 52  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Build a runnable Java application image.
- Package the tested checkpoint and locate the JAR.
- Build the image using the project directory as context.
- Run it against the prepared PostgreSQL fixture and inspect health.

## Prerequisites and continuity

Previous lesson: **Docker Fundamentals**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** A runtime image build only. Multi-stage optimization and image signing are future extensions.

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

A Dockerfile describes the runtime image. The supplied file uses a Java 21 runtime, copies the packaged JAR and health probe, selects a non-root user, and starts Java with an exec-form entry point. Build context and COPY paths must agree with the checkpoint project layout.

The build script runs Maven verification first, compiles the probe, then builds for Linux x86-64 to match the ECS lab. The local image tag is a convenient name; later delivery resolves an immutable registry digest. The runtime image tag is a teaching baseline and should be refreshed and resolved before an actual release.

## Demonstration walkthrough

1. Package the tested checkpoint and locate the JAR.
2. Build the image using the project directory as context.
3. Run it against the prepared PostgreSQL fixture and inspect health.

## Run or inspect

```sh
# From the package root; Docker must already be running.
export DB_PASSWORD="$(openssl rand -hex 24)"
bash scripts/build-image.sh
bash scripts/prepare-docker-lab.sh
bash episodes/day-52-dockerfile/demo/run.sh
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

GET http://127.0.0.1:8080/health returns status 200 and body `UP` after startup. Logs vary by timestamp. The script removes only its own API container on exit; the PostgreSQL fixture and data volume remain.


## Student challenge

Build the checkpoint image and verify the health route using the supplied runtime configuration.

- Tests succeed before docker build.
- The image contains the JAR and compiled probe.
- The non-root Java process starts and health returns UP.

## Common mistake

Copying target/*.jar when multiple JARs exist, or building from the wrong directory.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Running and Debugging Containers**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/run.sh](demo/run.sh)
- [solution/run.sh](solution/run.sh)

## References

- [Primary documentation](https://docs.docker.com/get-started/)
- [Shared reference list](../../REFERENCES.md)
