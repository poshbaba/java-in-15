# Day 40 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 40 of Java in Fifteen Minutes with Build with Posh. Today, return structured application data.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Returning JSON from Spring Boot | Welcome to Day 40 of Java in Fifteen Minutes with Build with Posh. Today: Return structured application data. |
| 2 | 30–70 | Learning objectives | Return structured application data. |
| 3 | 70–115 | Where this fits | Returning a Java object from a REST controller lets the framework serialize its data to JSON. The response property names come from the object's components. JSON numbers remain numbers; the displayed text is no longer one concatenated console sentence. |
| 4 | 115–180 | The core model | The starter returns a name-only map. The solution returns ApplicationSummary with id, name, environment, totalReplicas and healthyReplicas. Inspect the actual response keys and values rather than relying on property order. These values are prepared demonstration data and are not loaded from persistent storage. |
| 5 | 180–220 | Demo setup | Request /application and inspect the starter JSON. |
| 6 | 220–265 | Request /application and inspect the starter JSON. | Replace the name-only response with ApplicationSummary. |
| 7 | 265–305 | Read the input | Compare String and integer values in the response. |
| 8 | 305–350 | Trace the operation | Request /application and inspect the starter JSON. |
| 9 | 350–390 | Replace the name-only response with ApplicationSummary. | Replace the name-only response with ApplicationSummary. |
| 10 | 390–435 | Inspect the result | Compare String and integer values in the response. |
| 11 | 435–480 | Change one value | Request /application and inspect the starter JSON. |
| 12 | 480–515 | Demonstrate the common mistake | Replace the name-only response with ApplicationSummary. |
| 13 | 515–540 | Restore the working demo | Return structured application data. |
| 14 | 540–560 | The challenge outcome | Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record. |
| 15 | 560–600 | Challenge acceptance criteria | Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record. |
| 16 | 600–645 | Hint: locate the change | Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record. |
| 17 | 645–685 | Hint: preserve the contract | Return booking-api in QA with totalReplicas 20 and healthyReplicas 19 using the supplied record. |
| 18 | 685–720 | Challenge self-check | Response is valid JSON with all five summary fields.; Replica values are numeric.; Health endpoint continues to work. |
| 19 | 720–760 | Solution implementation | Response is valid JSON with all five summary fields.; Replica values are numeric.; Health endpoint continues to work. |
| 20 | 760–805 | Solution expected behavior | Response is valid JSON with all five summary fields.; Replica values are numeric.; Health endpoint continues to work. |
| 21 | 805–840 | Boundary and failure checks | Response is valid JSON with all five summary fields.; Replica values are numeric.; Health endpoint continues to work. |
| 22 | 840–875 | Recap | Return structured application data. |
| 23 | 875–900 | HTTP Methods and Status Codes | You have been learning with Build with Posh. Keep learning. Keep building. Next: HTTP Methods and Status Codes. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **HTTP Methods and Status Codes**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
