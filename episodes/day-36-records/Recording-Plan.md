# Day 36 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 36 of Java in Fifteen Minutes with Build with Posh. Today, define and use immutable data carriers.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Java Records | Welcome to Day 36 of Java in Fifteen Minutes with Build with Posh. Today: Define and use immutable data carriers. |
| 2 | 30–70 | Learning objectives | Define and use immutable data carriers. |
| 3 | 70–115 | Where this fits | A record declares a compact data carrier with named components. Java supplies accessors named after those components, value-based equals/hashCode, and a canonical constructor. Access name with name(), not getName(). Component fields cannot be reassigned after construction. |
| 4 | 115–180 | The core model | ApplicationSummary carries name, environment and replica information. Two records with equal component values compare equal. The solution adds DeploymentResult for an operation outcome. Records are shallowly immutable: a mutable object stored as a component can still change internally. The supplied components are Strings and primitive values. |
| 5 | 180–220 | Demo setup | Compare the record declaration with the earlier model boilerplate. |
| 6 | 220–265 | Compare the record declaration with the earlier model boilerplate. | Read component accessors and compare two equal summaries. |
| 7 | 265–305 | Read the input | Create and print a deployment result from existing summary values. |
| 8 | 305–350 | Trace the operation | Compare the record declaration with the earlier model boilerplate. |
| 9 | 350–390 | Read component accessors and compare two equal summaries. | Read component accessors and compare two equal summaries. |
| 10 | 390–435 | Inspect the result | Create and print a deployment result from existing summary values. |
| 11 | 435–480 | Change one value | Compare the record declaration with the earlier model boilerplate. |
| 12 | 480–515 | Demonstrate the common mistake | Read component accessors and compare two equal summaries. |
| 13 | 515–540 | Restore the working demo | Define and use immutable data carriers. |
| 14 | 540–560 | The challenge outcome | Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status. |
| 15 | 560–600 | Challenge acceptance criteria | Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status. |
| 16 | 600–645 | Hint: locate the change | Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status. |
| 17 | 645–685 | Hint: preserve the contract | Create DeploymentResult(application, environment, status), construct a SUCCESS result, and display its application and status. |
| 18 | 685–720 | Challenge self-check | Use a record declaration with the three named components.; Output includes booking-api: SUCCESS.; Record equality is checked using equal component values. |
| 19 | 720–760 | Solution implementation | Use a record declaration with the three named components.; Output includes booking-api: SUCCESS.; Record equality is checked using equal component values. |
| 20 | 760–805 | Solution expected behavior | Use a record declaration with the three named components.; Output includes booking-api: SUCCESS.; Record equality is checked using equal component values. |
| 21 | 805–840 | Boundary and failure checks | Use a record declaration with the three named components.; Output includes booking-api: SUCCESS.; Record equality is checked using equal component values. |
| 22 | 840–875 | Recap | Define and use immutable data carriers. |
| 23 | 875–900 | Logging with SLF4J | You have been learning with Build with Posh. Keep learning. Keep building. Next: Logging with SLF4J. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Logging with SLF4J**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
