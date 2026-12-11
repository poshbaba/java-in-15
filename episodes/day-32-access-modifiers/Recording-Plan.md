# Day 32 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 32 of Java in Fifteen Minutes with Build with Posh. Today, apply public and package access across a package boundary.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Access Across Packages | Welcome to Day 32 of Java in Fifteen Minutes with Build with Posh. Today: Apply public and package access across a package boundary. |
| 2 | 30–70 | Learning objectives | Apply public and package access across a package boundary. |
| 3 | 70–115 | Where this fits | Access is evaluated at the declaration and the caller. A public type can cross a package boundary; a member without an access modifier has package access. A private helper belongs to its declaring class. Imports never override these rules. |
| 4 | 115–180 | The core model | The demo exposes DeploymentService.deploy while keeping formatting inside that service package. The solution tightens the formatting helper to private because no other class needs it. Main still calls deploy successfully. The public behavior is stable even though implementation access becomes narrower. |
| 5 | 180–220 | Demo setup | Locate Main and DeploymentService in different source packages. |
| 6 | 220–265 | Locate Main and DeploymentService in different source packages. | Call the public deploy operation and verify its output. |
| 7 | 265–305 | Read the input | Attempt a separate direct helper call, read the access error, then remove that deliberate invalid call. |
| 8 | 305–350 | Trace the operation | Locate Main and DeploymentService in different source packages. |
| 9 | 350–390 | Call the public deploy operation and verify its output. | Call the public deploy operation and verify its output. |
| 10 | 390–435 | Inspect the result | Attempt a separate direct helper call, read the access error, then remove that deliberate invalid call. |
| 11 | 435–480 | Change one value | Locate Main and DeploymentService in different source packages. |
| 12 | 480–515 | Demonstrate the common mistake | Call the public deploy operation and verify its output. |
| 13 | 515–540 | Restore the working demo | Apply public and package access across a package boundary. |
| 14 | 540–560 | The challenge outcome | Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly. |
| 15 | 560–600 | Challenge acceptance criteria | Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly. |
| 16 | 600–645 | Hint: locate the change | Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly. |
| 17 | 645–685 | Hint: preserve the contract | Make format private. Keep Main calling only deploy, and verify that a caller in another package cannot invoke format directly. |
| 18 | 685–720 | Challenge self-check | The helper is private.; The public deploy method still compiles and prints Deploying booking-api.; The separate negative-access check fails compilation. |
| 19 | 720–760 | Solution implementation | The helper is private.; The public deploy method still compiles and prints Deploying booking-api.; The separate negative-access check fails compilation. |
| 20 | 760–805 | Solution expected behavior | The helper is private.; The public deploy method still compiles and prints Deploying booking-api.; The separate negative-access check fails compilation. |
| 21 | 805–840 | Boundary and failure checks | The helper is private.; The public deploy method still compiles and prints Deploying booking-api.; The separate negative-access check fails compilation. |
| 22 | 840–875 | Recap | Apply public and package access across a package boundary. |
| 23 | 875–900 | Choosing Java Collections | You have been learning with Build with Posh. Keep learning. Keep building. Next: Choosing Java Collections. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Choosing Java Collections**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
