# Day 35 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 35 of Java in Fifteen Minutes with Build with Posh. Today, filter and transform a collection without changing its source.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Java Streams | Welcome to Day 35 of Java in Fifteen Minutes with Build with Posh. Today: Filter and transform a collection without changing its source. |
| 2 | 30–70 | Learning objectives | Filter and transform a collection without changing its source. |
| 3 | 70–115 | Where this fits | A stream pipeline describes processing of a source collection. Filter keeps matching elements, map transforms each selected element, and toList collects the results. The pipeline does not run the terminal collection step merely because filter has been written. |
| 4 | 115–180 | The core model | The demo selects applications with health at least 95 and then extracts their names. It prints the source size afterward to show that filtering did not remove source elements. The solution adds a PROD filter. Only booking-api satisfies both the health and environment conditions in the supplied data. |
| 5 | 180–220 | Demo setup | Identify the source list, intermediate filters, and terminal toList. |
| 6 | 220–265 | Identify the source list, intermediate filters, and terminal toList. | Predict the selected names and source size. |
| 7 | 265–305 | Read the input | Test a filter that matches nothing and distinguish an empty result from an exception. |
| 8 | 305–350 | Trace the operation | Identify the source list, intermediate filters, and terminal toList. |
| 9 | 350–390 | Predict the selected names and source size. | Predict the selected names and source size. |
| 10 | 390–435 | Inspect the result | Test a filter that matches nothing and distinguish an empty result from an exception. |
| 11 | 435–480 | Change one value | Identify the source list, intermediate filters, and terminal toList. |
| 12 | 480–515 | Demonstrate the common mistake | Predict the selected names and source size. |
| 13 | 515–540 | Restore the working demo | Filter and transform a collection without changing its source. |
| 14 | 540–560 | The challenge outcome | Collect only names of healthy PROD applications. Keep the source collection unchanged. |
| 15 | 560–600 | Challenge acceptance criteria | Collect only names of healthy PROD applications. Keep the source collection unchanged. |
| 16 | 600–645 | Hint: locate the change | Collect only names of healthy PROD applications. Keep the source collection unchanged. |
| 17 | 645–685 | Hint: preserve the contract | Collect only names of healthy PROD applications. Keep the source collection unchanged. |
| 18 | 685–720 | Challenge self-check | Selected names are [booking-api].; Original size remains 3.; An unmatched environment yields an empty list. |
| 19 | 720–760 | Solution implementation | Selected names are [booking-api].; Original size remains 3.; An unmatched environment yields an empty list. |
| 20 | 760–805 | Solution expected behavior | Selected names are [booking-api].; Original size remains 3.; An unmatched environment yields an empty list. |
| 21 | 805–840 | Boundary and failure checks | Selected names are [booking-api].; Original size remains 3.; An unmatched environment yields an empty list. |
| 22 | 840–875 | Recap | Filter and transform a collection without changing its source. |
| 23 | 875–900 | Java Records | You have been learning with Build with Posh. Keep learning. Keep building. Next: Java Records. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Java Records**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
