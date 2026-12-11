# Day 53 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 53 of Java in Fifteen Minutes with Build with Posh. Today, diagnose container lifecycle and port failures.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Running and Debugging Containers | Welcome to Day 53 of Java in Fifteen Minutes with Build with Posh. Today: Diagnose container lifecycle and port failures. |
| 2 | 30–70 | Learning objectives | Diagnose container lifecycle and port failures. |
| 3 | 70–115 | Where this fits | Container logs describe the application process, while published ports describe how the host reaches it. A process can start successfully even when a host port maps to the wrong container port. Separate those observations before changing application code. |
| 4 | 115–180 | The core model | The demo intentionally maps host 8081 to container 8081 even though the API listens on 8080. Requests fail after a bounded wait and the logs are shown. The solution fixes the destination port. The script removes only its own temporary API container and keeps the database fixture. |
| 5 | 180–220 | Demo setup | Run or trace the labeled broken mapping. |
| 6 | 220–265 | Run or trace the labeled broken mapping. | Inspect startup logs and the actual listening port. |
| 7 | 265–305 | Read the input | Fix the destination port and repeat the same health request. |
| 8 | 305–350 | Trace the operation | Run or trace the labeled broken mapping. |
| 9 | 350–390 | Inspect startup logs and the actual listening port. | Inspect startup logs and the actual listening port. |
| 10 | 390–435 | Inspect the result | Fix the destination port and repeat the same health request. |
| 11 | 435–480 | Change one value | Run or trace the labeled broken mapping. |
| 12 | 480–515 | Demonstrate the common mistake | Inspect startup logs and the actual listening port. |
| 13 | 515–540 | Restore the working demo | Diagnose container lifecycle and port failures. |
| 14 | 540–560 | The challenge outcome | Repair 8081:8081 to 8081:8080 and document why the request now succeeds. |
| 15 | 560–600 | Challenge acceptance criteria | Repair 8081:8081 to 8081:8080 and document why the request now succeeds. |
| 16 | 600–645 | Hint: locate the change | Repair 8081:8081 to 8081:8080 and document why the request now succeeds. |
| 17 | 645–685 | Hint: preserve the contract | Repair 8081:8081 to 8081:8080 and document why the request now succeeds. |
| 18 | 685–720 | Challenge self-check | The broken example terminates with a nonzero exit.; The solution returns UP on host 8081.; No database volume is deleted. |
| 19 | 720–760 | Solution implementation | The broken example terminates with a nonzero exit.; The solution returns UP on host 8081.; No database volume is deleted. |
| 20 | 760–805 | Solution expected behavior | The broken example terminates with a nonzero exit.; The solution returns UP on host 8081.; No database volume is deleted. |
| 21 | 805–840 | Boundary and failure checks | The broken example terminates with a nonzero exit.; The solution returns UP on host 8081.; No database volume is deleted. |
| 22 | 840–875 | Recap | Diagnose container lifecycle and port failures. |
| 23 | 875–900 | Docker Compose and PostgreSQL | You have been learning with Build with Posh. Keep learning. Keep building. Next: Docker Compose and PostgreSQL. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Docker Compose and PostgreSQL**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
