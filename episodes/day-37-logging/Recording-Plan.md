# Day 37 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 37 of Java in Fifteen Minutes with Build with Posh. Today, use log levels and parameterized messages.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Logging with SLF4J | Welcome to Day 37 of Java in Fifteen Minutes with Build with Posh. Today: Use log levels and parameterized messages. |
| 2 | 30–70 | Learning objectives | Use log levels and parameterized messages. |
| 3 | 70–115 | Where this fits | SLF4J is a logging API. A logging provider must also be available at runtime; this package supplies slf4j-simple. An info message records a normal approved decision, while a warn message draws attention to a blocked review outcome. Placeholder arguments keep values separate from the message pattern. |
| 4 | 115–180 | The core model | The application's stdout contains Logging complete. Log messages go to stderr with provider formatting. Timestamps and thread labels are not stable expected output, so checks focus on the message, level and values. Log only the facts needed to diagnose behavior; passwords and tokens never belong in a log. |
| 5 | 180–220 | Demo setup | Inspect both logging dependencies and identify the runtime provider. |
| 6 | 220–265 | Inspect both logging dependencies and identify the runtime provider. | Run the approved health message and locate stderr. |
| 7 | 265–305 | Read the input | Add the blocked review message using warn and placeholders. |
| 8 | 305–350 | Trace the operation | Inspect both logging dependencies and identify the runtime provider. |
| 9 | 350–390 | Run the approved health message and locate stderr. | Run the approved health message and locate stderr. |
| 10 | 390–435 | Inspect the result | Add the blocked review message using warn and placeholders. |
| 11 | 435–480 | Change one value | Inspect both logging dependencies and identify the runtime provider. |
| 12 | 480–515 | Demonstrate the common mistake | Run the approved health message and locate stderr. |
| 13 | 515–540 | Restore the working demo | Use log levels and parameterized messages. |
| 14 | 540–560 | The challenge outcome | Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line. |
| 15 | 560–600 | Challenge acceptance criteria | Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line. |
| 16 | 600–645 | Hint: locate the change | Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line. |
| 17 | 645–685 | Hint: preserve the contract | Log booking-api at 95 percent as Approved, and payment-api at 85 percent as Review required. Keep the printed completion line. |
| 18 | 685–720 | Challenge self-check | Approved decision uses INFO.; Review decision uses WARN.; Values appear through placeholders; no secret values are logged. |
| 19 | 720–760 | Solution implementation | Approved decision uses INFO.; Review decision uses WARN.; Values appear through placeholders; no secret values are logged. |
| 20 | 760–805 | Solution expected behavior | Approved decision uses INFO.; Review decision uses WARN.; Values appear through placeholders; no secret values are logged. |
| 21 | 805–840 | Boundary and failure checks | Approved decision uses INFO.; Review decision uses WARN.; Values appear through placeholders; no secret values are logged. |
| 22 | 840–875 | Recap | Use log levels and parameterized messages. |
| 23 | 875–900 | Your First Spring Boot Application | You have been learning with Build with Posh. Keep learning. Keep building. Next: Your First Spring Boot Application. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Your First Spring Boot Application**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
