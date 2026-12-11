# Day 38 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 38 of Java in Fifteen Minutes with Build with Posh. Today, start a Java 21 Spring Boot application.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Your First Spring Boot Application | Welcome to Day 38 of Java in Fifteen Minutes with Build with Posh. Today: Start a Java 21 Spring Boot application. |
| 2 | 30–70 | Learning objectives | Start a Java 21 Spring Boot application. |
| 3 | 70–115 | Where this fits | Spring Boot starts an application using a main method and auto-configuration based on its dependencies. The Maven project keeps source and resources in the standard layout. CourseApplication is the entry point, and application.properties gives the application a name and port. |
| 4 | 115–180 | The core model | Run the project and read the startup output before changing anything. There is no controller endpoint yet. A 404 at the root path does not mean the application failed to start; it means no handler maps that path. The test starts the application and checks the configured name. |
| 5 | 180–220 | Demo setup | Locate the Boot parent, Java 21 setting and web dependency in pom.xml. |
| 6 | 220–265 | Locate the Boot parent, Java 21 setting and web dependency in pom.xml. | Start CourseApplication and identify the listening port. |
| 7 | 265–305 | Read the input | Change spring.application.name and restart to verify configuration. |
| 8 | 305–350 | Trace the operation | Locate the Boot parent, Java 21 setting and web dependency in pom.xml. |
| 9 | 350–390 | Start CourseApplication and identify the listening port. | Start CourseApplication and identify the listening port. |
| 10 | 390–435 | Inspect the result | Change spring.application.name and restart to verify configuration. |
| 11 | 435–480 | Change one value | Locate the Boot parent, Java 21 setting and web dependency in pom.xml. |
| 12 | 480–515 | Demonstrate the common mistake | Start CourseApplication and identify the listening port. |
| 13 | 515–540 | Restore the working demo | Start a Java 21 Spring Boot application. |
| 14 | 540–560 | The challenge outcome | Change the name to build-with-posh-solution and verify the application context reports that value. |
| 15 | 560–600 | Challenge acceptance criteria | Change the name to build-with-posh-solution and verify the application context reports that value. |
| 16 | 600–645 | Hint: locate the change | Change the name to build-with-posh-solution and verify the application context reports that value. |
| 17 | 645–685 | Hint: preserve the contract | Change the name to build-with-posh-solution and verify the application context reports that value. |
| 18 | 685–720 | Challenge self-check | Maven tests pass.; The configured name matches the solution value.; The application starts without needing a database. |
| 19 | 720–760 | Solution implementation | Maven tests pass.; The configured name matches the solution value.; The application starts without needing a database. |
| 20 | 760–805 | Solution expected behavior | Maven tests pass.; The configured name matches the solution value.; The application starts without needing a database. |
| 21 | 805–840 | Boundary and failure checks | Maven tests pass.; The configured name matches the solution value.; The application starts without needing a database. |
| 22 | 840–875 | Recap | Start a Java 21 Spring Boot application. |
| 23 | 875–900 | Your First REST Endpoint | You have been learning with Build with Posh. Keep learning. Keep building. Next: Your First REST Endpoint. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Your First REST Endpoint**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
