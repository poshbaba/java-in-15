# Day 53 — Running and Debugging Containers

**Build with Posh · Java in 15 Minutes**  
**Playlist:** Java Cloud Engineering (Days 51–60)  
**YouTube title:** Running and Debugging Containers in 15 Minutes | Day 53  
**Package status:** Written lesson and source package complete. Media production not started.

[Course index](../../README.md) · [Challenge](Student-Challenge.md) · [Solution walkthrough](Reference-Solution.md) · [Recording plan](Recording-Plan.md) · [Expected results](Expected-Results.md)

## Learning objectives

- Diagnose container lifecycle and port failures.
- Run or trace the labeled broken mapping.
- Inspect startup logs and the actual listening port.
- Fix the destination port and repeat the same health request.

## Prerequisites and continuity

Previous lesson: **Dockerize Spring Boot**. Java 21 and Maven are required for Java projects. See [setup](../../SETUP.md) for exact dependencies, PostgreSQL and test prerequisites. Docker/AWS lessons have additional explicit lab prerequisites.

**Topic boundary:** Lifecycle, logs and port diagnosis only; no orchestration or cloud infrastructure changes.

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

Container logs describe the application process, while published ports describe how the host reaches it. A process can start successfully even when a host port maps to the wrong container port. Separate those observations before changing application code.

The demo intentionally maps host 8081 to container 8081 even though the API listens on 8080. Requests fail after a bounded wait and the logs are shown. The solution fixes the destination port. The script removes only its own temporary API container and keeps the database fixture.

## Demonstration walkthrough

1. Run or trace the labeled broken mapping.
2. Inspect startup logs and the actual listening port.
3. Fix the destination port and repeat the same health request.

## Run or inspect

```sh
# From the package root; Docker must already be running.
export DB_PASSWORD="$(openssl rand -hex 24)"
bash scripts/build-image.sh
bash scripts/prepare-docker-lab.sh
bash episodes/day-53-container-troubleshooting/demo/run.sh
```

Run each demo or solution from its own directory. For cloud lessons, read the [AWS lab instructions](../../AWS-LAB.md); do not treat example commands as evidence of live execution.

## Expected behavior

# Intentional failure

The app listens on container port 8080, but this demo publishes container port 8081. Host health requests fail and the script exits 1 after bounded retries. Inspect logs, then use solution/run.sh.


## Student challenge

Repair 8081:8081 to 8081:8080 and document why the request now succeeds.

- The broken example terminates with a nonzero exit.
- The solution returns UP on host 8081.
- No database volume is deleted.

## Common mistake

Changing the host URL without checking which destination port is published.

## Verification

See [verification report](../../VERIFICATION.md) and the machine-readable verification files. Java projects were executed locally. Container and AWS examples have offline checks only; live Docker, ECR, ECS, RDS and GitHub workflow execution is not claimed.

## Next lesson

**Docker Compose and PostgreSQL**. Keep the working checkpoint and your challenge answer in separate folders.

## Source files

- [demo/run.sh](demo/run.sh)
- [solution/run.sh](solution/run.sh)

## References

- [Primary documentation](https://docs.docker.com/get-started/)
- [Shared reference list](../../REFERENCES.md)
