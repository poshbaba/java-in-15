# Day 47 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 47 of Java in Fifteen Minutes with Build with Posh. Today, return predictable JSON for expected API failures.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Consistent API Error Responses | Welcome to Day 47 of Java in Fifteen Minutes with Build with Posh. Today: Return predictable JSON for expected API failures. |
| 2 | 30–70 | Learning objectives | Return predictable JSON for expected API failures. |
| 3 | 70–115 | Where this fits | Consistent API errors let clients inspect a stable code and message instead of parsing framework stack traces. RestControllerAdvice translates expected exceptions into HTTP responses. Missing resources, invalid requests and duplicate names remain distinct cases. |
| 4 | 115–180 | The core model | The demo already formats not-found and invalid-input responses. Its non-404 expected error uses a generic ERROR code. The challenge names the duplicate response CONFLICT while preserving status 409. A malformed JSON body and a validation failure both receive INVALID_REQUEST without exposing internal implementation details. |
| 5 | 180–220 | Demo setup | Request an unknown application and inspect NOT_FOUND. |
| 6 | 220–265 | Request an unknown application and inspect NOT_FOUND. | Submit malformed JSON and inspect INVALID_REQUEST. |
| 7 | 265–305 | Read the input | Register a duplicate and give its 409 response a stable CONFLICT code. |
| 8 | 305–350 | Trace the operation | Request an unknown application and inspect NOT_FOUND. |
| 9 | 350–390 | Submit malformed JSON and inspect INVALID_REQUEST. | Submit malformed JSON and inspect INVALID_REQUEST. |
| 10 | 390–435 | Inspect the result | Register a duplicate and give its 409 response a stable CONFLICT code. |
| 11 | 435–480 | Change one value | Request an unknown application and inspect NOT_FOUND. |
| 12 | 480–515 | Demonstrate the common mistake | Submit malformed JSON and inspect INVALID_REQUEST. |
| 13 | 515–540 | Restore the working demo | Return predictable JSON for expected API failures. |
| 14 | 540–560 | The challenge outcome | Return code CONFLICT for duplicate-name failures while preserving the other response contracts. |
| 15 | 560–600 | Challenge acceptance criteria | Return code CONFLICT for duplicate-name failures while preserving the other response contracts. |
| 16 | 600–645 | Hint: locate the change | Return code CONFLICT for duplicate-name failures while preserving the other response contracts. |
| 17 | 645–685 | Hint: preserve the contract | Return code CONFLICT for duplicate-name failures while preserving the other response contracts. |
| 18 | 685–720 | Challenge self-check | Missing resource is 404 with NOT_FOUND.; Malformed/invalid input is 400 with INVALID_REQUEST.; Duplicate is 409 with CONFLICT. |
| 19 | 720–760 | Solution implementation | Missing resource is 404 with NOT_FOUND.; Malformed/invalid input is 400 with INVALID_REQUEST.; Duplicate is 409 with CONFLICT. |
| 20 | 760–805 | Solution expected behavior | Missing resource is 404 with NOT_FOUND.; Malformed/invalid input is 400 with INVALID_REQUEST.; Duplicate is 409 with CONFLICT. |
| 21 | 805–840 | Boundary and failure checks | Missing resource is 404 with NOT_FOUND.; Malformed/invalid input is 400 with INVALID_REQUEST.; Duplicate is 409 with CONFLICT. |
| 22 | 840–875 | Recap | Return predictable JSON for expected API failures. |
| 23 | 875–900 | SQL with PostgreSQL | You have been learning with Build with Posh. Keep learning. Keep building. Next: SQL with PostgreSQL. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **SQL with PostgreSQL**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
