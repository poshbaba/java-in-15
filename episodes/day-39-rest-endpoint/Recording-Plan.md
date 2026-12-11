# Day 39 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 39 of Java in Fifteen Minutes with Build with Posh. Today, map a GET request to a controller method.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Your First REST Endpoint | Welcome to Day 39 of Java in Fifteen Minutes with Build with Posh. Today: Map a GET request to a controller method. |
| 2 | 30–70 | Learning objectives | Map a GET request to a controller method. |
| 3 | 70–115 | Where this fits | A controller maps an incoming request to a Java method. RestController writes the method result into the response body. GetMapping("/health") selects the GET method and the /health path. The returned String UP is the teaching response. |
| 4 | 115–180 | The core model | The HTTP status and body are separate observations. A successful request returns 200 and UP. A different path does not automatically select this method. This endpoint is a simple lesson health response; it is not Spring Boot Actuator or proof that every downstream dependency is healthy. |
| 5 | 180–220 | Demo setup | Read the annotations and map GET /health to health(). |
| 6 | 220–265 | Read the annotations and map GET /health to health(). | Call the running server with curl and inspect status and body. |
| 7 | 265–305 | Read the input | Request a missing route, then add /welcome in the solution. |
| 8 | 305–350 | Trace the operation | Read the annotations and map GET /health to health(). |
| 9 | 350–390 | Call the running server with curl and inspect status and body. | Call the running server with curl and inspect status and body. |
| 10 | 390–435 | Inspect the result | Request a missing route, then add /welcome in the solution. |
| 11 | 435–480 | Change one value | Read the annotations and map GET /health to health(). |
| 12 | 480–515 | Demonstrate the common mistake | Call the running server with curl and inspect status and body. |
| 13 | 515–540 | Restore the working demo | Map a GET request to a controller method. |
| 14 | 540–560 | The challenge outcome | Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh. |
| 15 | 560–600 | Challenge acceptance criteria | Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh. |
| 16 | 600–645 | Hint: locate the change | Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh. |
| 17 | 645–685 | Hint: preserve the contract | Add GET /welcome returning Welcome to Java in 15 Minutes with Build with Posh. |
| 18 | 685–720 | Challenge self-check | GET /health remains 200 with UP.; GET /welcome is 200 with the exact welcome message.; No database or deployment operation is invoked. |
| 19 | 720–760 | Solution implementation | GET /health remains 200 with UP.; GET /welcome is 200 with the exact welcome message.; No database or deployment operation is invoked. |
| 20 | 760–805 | Solution expected behavior | GET /health remains 200 with UP.; GET /welcome is 200 with the exact welcome message.; No database or deployment operation is invoked. |
| 21 | 805–840 | Boundary and failure checks | GET /health remains 200 with UP.; GET /welcome is 200 with the exact welcome message.; No database or deployment operation is invoked. |
| 22 | 840–875 | Recap | Map a GET request to a controller method. |
| 23 | 875–900 | Returning JSON from Spring Boot | You have been learning with Build with Posh. Keep learning. Keep building. Next: Returning JSON from Spring Boot. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Returning JSON from Spring Boot**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
