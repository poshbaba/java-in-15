# Day 54 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 54 of Java in Fifteen Minutes with Build with Posh. Today, run the API and a persistent database together.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Docker Compose and PostgreSQL | Welcome to Day 54 of Java in Fifteen Minutes with Build with Posh. Today: Run the API and a persistent database together. |
| 2 | 30–70 | Learning objectives | Run the API and a persistent database together. |
| 3 | 70–115 | Where this fits | Compose names a group of services and their configuration. The API reaches PostgreSQL by the database service name on the Compose network, not by localhost. A health-based dependency waits for database readiness; application health verifies that a database query can succeed. |
| 4 | 115–180 | The core model | PostgreSQL data lives in a named volume rather than the API container filesystem. Bringing containers down and recreating them preserves the volume unless it is explicitly removed. The lesson binds the API to the local workstation only. Environment variables provide the disposable lab password without committing it. |
| 5 | 180–220 | Demo setup | Read both service definitions and their network names. |
| 6 | 220–265 | Read both service definitions and their network names. | Start the stack and register an application. |
| 7 | 265–305 | Read the input | Run down without -v, recreate the stack, and retrieve the record. |
| 8 | 305–350 | Trace the operation | Read both service definitions and their network names. |
| 9 | 350–390 | Start the stack and register an application. | Start the stack and register an application. |
| 10 | 390–435 | Inspect the result | Run down without -v, recreate the stack, and retrieve the record. |
| 11 | 435–480 | Change one value | Read both service definitions and their network names. |
| 12 | 480–515 | Demonstrate the common mistake | Start the stack and register an application. |
| 13 | 515–540 | Restore the working demo | Run the API and a persistent database together. |
| 14 | 540–560 | The challenge outcome | Prove application data remains after containers are recreated with the same Compose project and volume. |
| 15 | 560–600 | Challenge acceptance criteria | Prove application data remains after containers are recreated with the same Compose project and volume. |
| 16 | 600–645 | Hint: locate the change | Prove application data remains after containers are recreated with the same Compose project and volume. |
| 17 | 645–685 | Hint: preserve the contract | Prove application data remains after containers are recreated with the same Compose project and volume. |
| 18 | 685–720 | Challenge self-check | Both services become healthy.; A saved record remains after down/up.; The persistence test never uses down -v. |
| 19 | 720–760 | Solution implementation | Both services become healthy.; A saved record remains after down/up.; The persistence test never uses down -v. |
| 20 | 760–805 | Solution expected behavior | Both services become healthy.; A saved record remains after down/up.; The persistence test never uses down -v. |
| 21 | 805–840 | Boundary and failure checks | Both services become healthy.; A saved record remains after down/up.; The persistence test never uses down -v. |
| 22 | 840–875 | Recap | Run the API and a persistent database together. |
| 23 | 875–900 | AWS Deployment Architecture | You have been learning with Build with Posh. Keep learning. Keep building. Next: AWS Deployment Architecture. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **AWS Deployment Architecture**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
