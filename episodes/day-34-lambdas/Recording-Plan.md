# Day 34 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 34 of Java in Fifteen Minutes with Build with Posh. Today, write and apply a Predicate<Application> lambda.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Lambdas and Functional Interfaces | Welcome to Day 34 of Java in Fifteen Minutes with Build with Posh. Today: Write and apply a Predicate<Application> lambda. |
| 2 | 30–70 | Learning objectives | Write and apply a Predicate<Application> lambda. |
| 3 | 70–115 | Where this fits | A functional interface has one abstract operation that a lambda can supply. Predicate<Application> represents a boolean test of an Application. The app parameter is the value supplied when test is called; the expression after the arrow computes the result. |
| 4 | 115–180 | The core model | The demo separates a health condition from the calls that apply it. A 95-percent booking application matches, while an 85-percent payment application does not. Changing the predicate changes selection without rewriting the application model. This is an ordinary Java value passed through a familiar method call. |
| 5 | 180–220 | Demo setup | Read Predicate<Application> and identify the input and boolean result. |
| 6 | 220–265 | Read Predicate<Application> and identify the input and boolean result. | Evaluate selected.test for each application before running. |
| 7 | 265–305 | Read the input | Replace the health condition with an environment comparison. |
| 8 | 305–350 | Trace the operation | Read Predicate<Application> and identify the input and boolean result. |
| 9 | 350–390 | Evaluate selected.test for each application before running. | Evaluate selected.test for each application before running. |
| 10 | 390–435 | Inspect the result | Replace the health condition with an environment comparison. |
| 11 | 435–480 | Change one value | Read Predicate<Application> and identify the input and boolean result. |
| 12 | 480–515 | Demonstrate the common mistake | Evaluate selected.test for each application before running. |
| 13 | 515–540 | Restore the working demo | Write and apply a Predicate<Application> lambda. |
| 14 | 540–560 | The challenge outcome | Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects. |
| 15 | 560–600 | Challenge acceptance criteria | Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects. |
| 16 | 600–645 | Hint: locate the change | Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects. |
| 17 | 645–685 | Hint: preserve the contract | Write a predicate that selects QA applications. Apply it to the existing booking/PROD and payment/QA objects. |
| 18 | 685–720 | Challenge self-check | booking-api produces false.; payment-api produces true.; Use String.equals for the environment comparison. |
| 19 | 720–760 | Solution implementation | booking-api produces false.; payment-api produces true.; Use String.equals for the environment comparison. |
| 20 | 760–805 | Solution expected behavior | booking-api produces false.; payment-api produces true.; Use String.equals for the environment comparison. |
| 21 | 805–840 | Boundary and failure checks | booking-api produces false.; payment-api produces true.; Use String.equals for the environment comparison. |
| 22 | 840–875 | Recap | Write and apply a Predicate<Application> lambda. |
| 23 | 875–900 | Java Streams | You have been learning with Build with Posh. Keep learning. Keep building. Next: Java Streams. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Java Streams**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
