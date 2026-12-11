# Day 51 — Docker Fundamentals

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Docker Fundamentals in 15 Minutes | Day 51  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Distinguish an image, container, process, and port mapping.
- Inspect the prepared image and startup command.
- Run the API using the supplied network and database fixture.
- Reach the same container port through another host port.

## Prerequisites and continuity

Previous lesson: **Deployment Manager REST API**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** The image and database are prepared prerequisites. Dockerfile authoring begins on Day 52.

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

An image is a packaged filesystem and startup definition. A container is a running instance with its own lifecycle. The Java process runs inside the container, while the host reaches it through a published port. The left side of a port mapping belongs to the host; the right side belongs to the container.

Use the prepared checkpoint image and instructor-provided PostgreSQL fixture. Those prerequisites are supplied explicitly so this lesson can focus on operation. The API waits for its database, exposes its health route, and is removed by the script when the exercise exits. The database fixture and volume remain.

## Demonstration walkthrough

1. Inspect the prepared image and startup command.
2. Run the API using the supplied network and database fixture.
3. Reach the same container port through another host port.

## Run or inspect

```sh
# From the package root; Docker must already be running.
export DB_PASSWORD="$(openssl rand -hex 24)"
bash scripts/build-image.sh
bash scripts/prepare-docker-lab.sh
bash episodes/day-51-docker/demo/run.sh
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Expected result

GET http://127.0.0.1:8080/health returns status 200 and body `UP` after startup. Logs vary by timestamp. The script removes only its own API container on exit; the PostgreSQL fixture and data volume remain.


## Student challenge

Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process.

- Host 8081 reaches container 8080.
- GET /health returns UP.
- Stopping the API container does not delete the database fixture.

## Common mistake

Expecting EXPOSE to publish a host port automatically.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Dockerize Spring Boot**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/run.sh](demo/run.sh)
- [solution/run.sh](solution/run.sh)

## References

- [Primary documentation](https://docs.docker.com/get-started/)
- [Shared reference list](../../REFERENCES.md)
