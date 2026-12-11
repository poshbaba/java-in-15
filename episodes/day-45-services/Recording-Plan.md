# Day 45 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 45 of Java in Fifteen Minutes with Build with Posh. Today, move inventory behavior into a service.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Spring Boot Services | Welcome to Day 45 of Java in Fifteen Minutes with Build with Posh. Today: Move inventory behavior into a service. |
| 2 | 30–70 | Learning objectives | Move inventory behavior into a service. |
| 3 | 70–115 | Where this fits | A controller translates HTTP input and output. A service owns application behavior such as normalizing a name, detecting a duplicate, and managing inventory entries. Moving that behavior into a service reduces the controller to delegation. |
| 4 | 115–180 | The core model | This snapshot constructs the service directly so the responsibility split can be understood before dependency injection. The solution trims and lowercases application names and rejects an existing canonical name. Its in-memory store is a sequential teaching implementation, not a concurrency-safe production registry. |
| 5 | 180–220 | Demo setup | Trace controller → ApplicationService → in-memory inventory. |
| 6 | 220–265 | Trace controller → ApplicationService → in-memory inventory. | Register and retrieve one application. |
| 7 | 265–305 | Read the input | Attempt the uppercase equivalent of an existing name and add duplicate detection. |
| 8 | 305–350 | Trace the operation | Trace controller → ApplicationService → in-memory inventory. |
| 9 | 350–390 | Register and retrieve one application. | Register and retrieve one application. |
| 10 | 390–435 | Inspect the result | Attempt the uppercase equivalent of an existing name and add duplicate detection. |
| 11 | 435–480 | Change one value | Trace controller → ApplicationService → in-memory inventory. |
| 12 | 480–515 | Demonstrate the common mistake | Register and retrieve one application. |
| 13 | 515–540 | Restore the working demo | Move inventory behavior into a service. |
| 14 | 540–560 | The challenge outcome | Place duplicate detection in ApplicationService and reject BOOKING-API after booking-api has been registered. |
| 15 | 560–600 | Challenge acceptance criteria | Place duplicate detection in ApplicationService and reject BOOKING-API after booking-api has been registered. |
| 16 | 600–645 | Hint: locate the change | Place duplicate detection in ApplicationService and reject BOOKING-API after booking-api has been registered. |
| 17 | 645–685 | Hint: preserve the contract | Place duplicate detection in ApplicationService and reject BOOKING-API after booking-api has been registered. |
| 18 | 685–720 | Challenge self-check | First registration returns 201.; Canonical duplicate returns 409.; Listing and id lookup retain the original record. |
| 19 | 720–760 | Solution implementation | First registration returns 201.; Canonical duplicate returns 409.; Listing and id lookup retain the original record. |
| 20 | 760–805 | Solution expected behavior | First registration returns 201.; Canonical duplicate returns 409.; Listing and id lookup retain the original record. |
| 21 | 805–840 | Boundary and failure checks | First registration returns 201.; Canonical duplicate returns 409.; Listing and id lookup retain the original record. |
| 22 | 840–875 | Recap | Move inventory behavior into a service. |
| 23 | 875–900 | Constructor Dependency Injection | You have been learning with Build with Posh. Keep learning. Keep building. Next: Constructor Dependency Injection. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Constructor Dependency Injection**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
