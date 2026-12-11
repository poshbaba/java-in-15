# Day 42 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 42 of Java in Fifteen Minutes with Build with Posh. Today, read an identifier and filter a resource collection.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Path Variables and Query Parameters | Welcome to Day 42 of Java in Fifteen Minutes with Build with Posh. Today: Read an identifier and filter a resource collection. |
| 2 | 30–70 | Learning objectives | Read an identifier and filter a resource collection. |
| 3 | 70–115 | Where this fits | A path variable identifies a particular resource. A query parameter can narrow a collection request without changing the resource path. Applications/{id} retrieves one identifier; applications?environment=QA asks for matching collection entries. |
| 4 | 115–180 | The core model | The supplied inventory has booking-api in QA and payment-api in DEV. A missing identifier returns 404. A filter matching no entries returns 200 with an empty list. Those outcomes have different meanings: an empty collection is a successful search, while an absent requested resource is not found. |
| 5 | 180–220 | Demo setup | Request application 1 and an unknown identifier. |
| 6 | 220–265 | Request application 1 and an unknown identifier. | Request the full application collection. |
| 7 | 265–305 | Read the input | Add the environment condition and compare QA with unmatched STG. |
| 8 | 305–350 | Trace the operation | Request application 1 and an unknown identifier. |
| 9 | 350–390 | Request the full application collection. | Request the full application collection. |
| 10 | 390–435 | Inspect the result | Add the environment condition and compare QA with unmatched STG. |
| 11 | 435–480 | Change one value | Request application 1 and an unknown identifier. |
| 12 | 480–515 | Demonstrate the common mistake | Request the full application collection. |
| 13 | 515–540 | Restore the working demo | Read an identifier and filter a resource collection. |
| 14 | 540–560 | The challenge outcome | Implement the environment filter while retaining unfiltered listing when the query parameter is absent. |
| 15 | 560–600 | Challenge acceptance criteria | Implement the environment filter while retaining unfiltered listing when the query parameter is absent. |
| 16 | 600–645 | Hint: locate the change | Implement the environment filter while retaining unfiltered listing when the query parameter is absent. |
| 17 | 645–685 | Hint: preserve the contract | Implement the environment filter while retaining unfiltered listing when the query parameter is absent. |
| 18 | 685–720 | Challenge self-check | QA returns booking-api only.; STG returns [].; An unknown id remains 404. |
| 19 | 720–760 | Solution implementation | QA returns booking-api only.; STG returns [].; An unknown id remains 404. |
| 20 | 760–805 | Solution expected behavior | QA returns booking-api only.; STG returns [].; An unknown id remains 404. |
| 21 | 805–840 | Boundary and failure checks | QA returns booking-api only.; STG returns [].; An unknown id remains 404. |
| 22 | 840–875 | Recap | Read an identifier and filter a resource collection. |
| 23 | 875–900 | Reading JSON Request Bodies | You have been learning with Build with Posh. Keep learning. Keep building. Next: Reading JSON Request Bodies. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Reading JSON Request Bodies**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
