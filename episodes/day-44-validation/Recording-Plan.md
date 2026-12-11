# Day 44 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 44 of Java in Fifteen Minutes with Build with Posh. Today, validate transport input separately from stored application data.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Request DTOs and Validation | Welcome to Day 44 of Java in Fifteen Minutes with Build with Posh. Today: Validate transport input separately from stored application data. |
| 2 | 30–70 | Learning objectives | Validate transport input separately from stored application data. |
| 3 | 70–115 | Where this fits | A request DTO describes the input accepted at the API boundary. Bean Validation constraints state which values are acceptable, and Valid triggers validation when the controller receives the DTO. The domain/storage representation remains a separate concern. |
| 4 | 115–180 | The core model | A valid registration needs a nonblank name, one supported environment, a positive total, and a healthy count between zero and total. The cross-field check handles the relationship between the two counts. Invalid requests return 400 before the handler constructs a successful summary. The starter removes the constraints so the challenge has an observable behavior change. |
| 5 | 180–220 | Demo setup | Compare the DTO components with a valid request. |
| 6 | 220–265 | Compare the DTO components with a valid request. | Add individual constraints and the cross-field assertion. |
| 7 | 265–305 | Read the input | Send blank-name, zero-total and healthy-greater-than-total requests. |
| 8 | 305–350 | Trace the operation | Compare the DTO components with a valid request. |
| 9 | 350–390 | Add individual constraints and the cross-field assertion. | Add individual constraints and the cross-field assertion. |
| 10 | 390–435 | Inspect the result | Send blank-name, zero-total and healthy-greater-than-total requests. |
| 11 | 435–480 | Change one value | Compare the DTO components with a valid request. |
| 12 | 480–515 | Demonstrate the common mistake | Add individual constraints and the cross-field assertion. |
| 13 | 515–540 | Restore the working demo | Validate transport input separately from stored application data. |
| 14 | 540–560 | The challenge outcome | Restore the constraints so valid input is accepted and each supplied invalid input is rejected. |
| 15 | 560–600 | Challenge acceptance criteria | Restore the constraints so valid input is accepted and each supplied invalid input is rejected. |
| 16 | 600–645 | Hint: locate the change | Restore the constraints so valid input is accepted and each supplied invalid input is rejected. |
| 17 | 645–685 | Hint: preserve the contract | Restore the constraints so valid input is accepted and each supplied invalid input is rejected. |
| 18 | 685–720 | Challenge self-check | Valid registration returns 201.; Blank name and zero total return 400.; Healthy count greater than total returns 400. |
| 19 | 720–760 | Solution implementation | Valid registration returns 201.; Blank name and zero total return 400.; Healthy count greater than total returns 400. |
| 20 | 760–805 | Solution expected behavior | Valid registration returns 201.; Blank name and zero total return 400.; Healthy count greater than total returns 400. |
| 21 | 805–840 | Boundary and failure checks | Valid registration returns 201.; Blank name and zero total return 400.; Healthy count greater than total returns 400. |
| 22 | 840–875 | Recap | Validate transport input separately from stored application data. |
| 23 | 875–900 | Spring Boot Services | You have been learning with Build with Posh. Keep learning. Keep building. Next: Spring Boot Services. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Spring Boot Services**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
