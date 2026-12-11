# Day 50 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 50 of Java in Fifteen Minutes with Build with Posh. Today, integrate a persistent application and simulated deployment API.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Deployment Manager REST API | Welcome to Day 50 of Java in Fifteen Minutes with Build with Posh. Today: Integrate a persistent application and simulated deployment API. |
| 2 | 30–70 | Learning objectives | Integrate a persistent application and simulated deployment API. |
| 3 | 70–115 | Where this fits | The capstone combines boundary validation, service behavior, consistent errors and PostgreSQL persistence. Register an application, retrieve it, then submit a deployment simulation that references its identifier. The result itself is persisted and can be retrieved by deployment id. |
| 4 | 115–180 | The core model | Health at or above 95 is Approved and produces SUCCESS. Health from 80 to below 95 requires review and remains BLOCKED. Lower health is Rejected and BLOCKED. The API records a deterministic simulation; it does not contact ECS or provision a service. Environment filtering reuses Day 42 and remains available through the persistent service. |
| 5 | 180–220 | Demo setup | Register booking-api with 19 healthy replicas out of 20. |
| 6 | 220–265 | Register booking-api with 19 healthy replicas out of 20. | Create and retrieve its deployment result. |
| 7 | 265–305 | Read the input | Repeat with 17 and 15 healthy replicas and verify blocked decisions. |
| 8 | 305–350 | Trace the operation | Register booking-api with 19 healthy replicas out of 20. |
| 9 | 350–390 | Create and retrieve its deployment result. | Create and retrieve its deployment result. |
| 10 | 390–435 | Inspect the result | Repeat with 17 and 15 healthy replicas and verify blocked decisions. |
| 11 | 435–480 | Change one value | Register booking-api with 19 healthy replicas out of 20. |
| 12 | 480–515 | Demonstrate the common mistake | Create and retrieve its deployment result. |
| 13 | 515–540 | Restore the working demo | Integrate a persistent application and simulated deployment API. |
| 14 | 540–560 | The challenge outcome | Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases. |
| 15 | 560–600 | Challenge acceptance criteria | Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases. |
| 16 | 600–645 | Hint: locate the change | Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases. |
| 17 | 645–685 | Hint: preserve the contract | Execute and document the complete request flow for QA and PROD, including approved, review, rejected, duplicate and missing-resource cases. |
| 18 | 685–720 | Challenge self-check | All five contracted endpoints work.; Only Approved produces SUCCESS.; Application and deployment results remain in PostgreSQL.; Invalid and missing inputs preserve their error contracts. |
| 19 | 720–760 | Solution implementation | All five contracted endpoints work.; Only Approved produces SUCCESS.; Application and deployment results remain in PostgreSQL.; Invalid and missing inputs preserve their error contracts. |
| 20 | 760–805 | Solution expected behavior | All five contracted endpoints work.; Only Approved produces SUCCESS.; Application and deployment results remain in PostgreSQL.; Invalid and missing inputs preserve their error contracts. |
| 21 | 805–840 | Boundary and failure checks | All five contracted endpoints work.; Only Approved produces SUCCESS.; Application and deployment results remain in PostgreSQL.; Invalid and missing inputs preserve their error contracts. |
| 22 | 840–875 | Recap | Integrate a persistent application and simulated deployment API. |
| 23 | 875–900 | Docker Fundamentals | You have been learning with Build with Posh. Keep learning. Keep building. Next: Docker Fundamentals. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Docker Fundamentals**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
