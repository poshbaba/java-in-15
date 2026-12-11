# Day 51 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 51 of Java in Fifteen Minutes with Build with Posh. Today, distinguish an image, container, process, and port mapping.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Docker Fundamentals | Welcome to Day 51 of Java in Fifteen Minutes with Build with Posh. Today: Distinguish an image, container, process, and port mapping. |
| 2 | 30–70 | Learning objectives | Distinguish an image, container, process, and port mapping. |
| 3 | 70–115 | Where this fits | An image is a packaged filesystem and startup definition. A container is a running instance with its own lifecycle. The Java process runs inside the container, while the host reaches it through a published port. The left side of a port mapping belongs to the host; the right side belongs to the container. |
| 4 | 115–180 | The core model | Use the prepared checkpoint image and instructor-provided PostgreSQL fixture. Those prerequisites are supplied explicitly so this lesson can focus on operation. The API waits for its database, exposes its health route, and is removed by the script when the exercise exits. The database fixture and volume remain. |
| 5 | 180–220 | Demo setup | Inspect the prepared image and startup command. |
| 6 | 220–265 | Inspect the prepared image and startup command. | Run the API using the supplied network and database fixture. |
| 7 | 265–305 | Read the input | Reach the same container port through another host port. |
| 8 | 305–350 | Trace the operation | Inspect the prepared image and startup command. |
| 9 | 350–390 | Run the API using the supplied network and database fixture. | Run the API using the supplied network and database fixture. |
| 10 | 390–435 | Inspect the result | Reach the same container port through another host port. |
| 11 | 435–480 | Change one value | Inspect the prepared image and startup command. |
| 12 | 480–515 | Demonstrate the common mistake | Run the API using the supplied network and database fixture. |
| 13 | 515–540 | Restore the working demo | Distinguish an image, container, process, and port mapping. |
| 14 | 540–560 | The challenge outcome | Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process. |
| 15 | 560–600 | Challenge acceptance criteria | Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process. |
| 16 | 600–645 | Hint: locate the change | Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process. |
| 17 | 645–685 | Hint: preserve the contract | Run the image on host port 8081 while keeping container port 8080. Verify the health response and identify the Java process. |
| 18 | 685–720 | Challenge self-check | Host 8081 reaches container 8080.; GET /health returns UP.; Stopping the API container does not delete the database fixture. |
| 19 | 720–760 | Solution implementation | Host 8081 reaches container 8080.; GET /health returns UP.; Stopping the API container does not delete the database fixture. |
| 20 | 760–805 | Solution expected behavior | Host 8081 reaches container 8080.; GET /health returns UP.; Stopping the API container does not delete the database fixture. |
| 21 | 805–840 | Boundary and failure checks | Host 8081 reaches container 8080.; GET /health returns UP.; Stopping the API container does not delete the database fixture. |
| 22 | 840–875 | Recap | Distinguish an image, container, process, and port mapping. |
| 23 | 875–900 | Dockerize Spring Boot | You have been learning with Build with Posh. Keep learning. Keep building. Next: Dockerize Spring Boot. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Dockerize Spring Boot**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
