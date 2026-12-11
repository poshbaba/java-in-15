# Day 52 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 52 of Java in Fifteen Minutes with Build with Posh. Today, build a runnable Java application image.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Dockerize Spring Boot | Welcome to Day 52 of Java in Fifteen Minutes with Build with Posh. Today: Build a runnable Java application image. |
| 2 | 30–70 | Learning objectives | Build a runnable Java application image. |
| 3 | 70–115 | Where this fits | A Dockerfile describes the runtime image. The supplied file uses a Java 21 runtime, copies the packaged JAR and health probe, selects a non-root user, and starts Java with an exec-form entry point. Build context and COPY paths must agree with the checkpoint project layout. |
| 4 | 115–180 | The core model | The build script runs Maven verification first, compiles the probe, then builds for Linux x86-64 to match the ECS lab. The local image tag is a convenient name; later delivery resolves an immutable registry digest. The runtime image tag is a teaching baseline and should be refreshed and resolved before an actual release. |
| 5 | 180–220 | Demo setup | Package the tested checkpoint and locate the JAR. |
| 6 | 220–265 | Package the tested checkpoint and locate the JAR. | Build the image using the project directory as context. |
| 7 | 265–305 | Read the input | Run it against the prepared PostgreSQL fixture and inspect health. |
| 8 | 305–350 | Trace the operation | Package the tested checkpoint and locate the JAR. |
| 9 | 350–390 | Build the image using the project directory as context. | Build the image using the project directory as context. |
| 10 | 390–435 | Inspect the result | Run it against the prepared PostgreSQL fixture and inspect health. |
| 11 | 435–480 | Change one value | Package the tested checkpoint and locate the JAR. |
| 12 | 480–515 | Demonstrate the common mistake | Build the image using the project directory as context. |
| 13 | 515–540 | Restore the working demo | Build a runnable Java application image. |
| 14 | 540–560 | The challenge outcome | Build the checkpoint image and verify the health route using the supplied runtime configuration. |
| 15 | 560–600 | Challenge acceptance criteria | Build the checkpoint image and verify the health route using the supplied runtime configuration. |
| 16 | 600–645 | Hint: locate the change | Build the checkpoint image and verify the health route using the supplied runtime configuration. |
| 17 | 645–685 | Hint: preserve the contract | Build the checkpoint image and verify the health route using the supplied runtime configuration. |
| 18 | 685–720 | Challenge self-check | Tests succeed before docker build.; The image contains the JAR and compiled probe.; The non-root Java process starts and health returns UP. |
| 19 | 720–760 | Solution implementation | Tests succeed before docker build.; The image contains the JAR and compiled probe.; The non-root Java process starts and health returns UP. |
| 20 | 760–805 | Solution expected behavior | Tests succeed before docker build.; The image contains the JAR and compiled probe.; The non-root Java process starts and health returns UP. |
| 21 | 805–840 | Boundary and failure checks | Tests succeed before docker build.; The image contains the JAR and compiled probe.; The non-root Java process starts and health returns UP. |
| 22 | 840–875 | Recap | Build a runnable Java application image. |
| 23 | 875–900 | Running and Debugging Containers | You have been learning with Build with Posh. Keep learning. Keep building. Next: Running and Debugging Containers. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Running and Debugging Containers**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
