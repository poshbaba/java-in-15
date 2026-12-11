# Day 60 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 60 of Java in Fifteen Minutes with Build with Posh. Today, deliver a tested image using OIDC and verify or roll back the service.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Automated Java Delivery to AWS | Welcome to Day 60 of Java in Fifteen Minutes with Build with Posh. Today: Deliver a tested image using OIDC and verify or roll back the service. |
| 2 | 30–70 | Learning objectives | Deliver a tested image using OIDC and verify or roll back the service. |
| 3 | 70–115 | Where this fits | The final workflow connects the verified code to controlled AWS delivery. It runs manually from main and uses the lab environment. OIDC obtains temporary AWS credentials through the scoped role; no long-lived access key is placed in the repository. |
| 4 | 115–180 | The core model | A unique commit/run/attempt tag avoids collisions in the immutable ECR repository. The script tests before publishing, resolves the digest, registers a task revision and verifies exact revision plus health. The prior definition is saved in the workflow summary. Rollback selects that known revision and must be followed by health verification. The API still simulates business deployments; the pipeline deploys the course API itself. |
| 5 | 180–220 | Demo setup | Configure lab environment variables from stack outputs and protect main/environment access. |
| 6 | 220–265 | Configure lab environment variables from stack outputs and protect main/environment access. | Run the manual workflow and trace tests → ECR digest → ECS revision. |
| 7 | 265–305 | Read the input | Verify the service, record evidence and rehearse a rollback to the saved revision. |
| 8 | 305–350 | Trace the operation | Configure lab environment variables from stack outputs and protect main/environment access. |
| 9 | 350–390 | Run the manual workflow and trace tests → ECR digest → ECS revision. | Run the manual workflow and trace tests → ECR digest → ECS revision. |
| 10 | 390–435 | Inspect the result | Verify the service, record evidence and rehearse a rollback to the saved revision. |
| 11 | 435–480 | Change one value | Configure lab environment variables from stack outputs and protect main/environment access. |
| 12 | 480–515 | Demonstrate the common mistake | Run the manual workflow and trace tests → ECR digest → ECS revision. |
| 13 | 515–540 | Restore the working demo | Deliver a tested image using OIDC and verify or roll back the service. |
| 14 | 540–560 | The challenge outcome | Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan. |
| 15 | 560–600 | Challenge acceptance criteria | Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan. |
| 16 | 600–645 | Hint: locate the change | Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan. |
| 17 | 645–685 | Hint: preserve the contract | Release a small verified application change, record commit/image/task identities, and demonstrate a health-checked rollback plan. |
| 18 | 685–720 | Challenge self-check | OIDC trust is restricted to the intended repository and lab environment.; Tests finish before publication.; Running revision and digest match the intended release.; Rollback evidence and cleanup status are recorded. |
| 19 | 720–760 | Solution implementation | OIDC trust is restricted to the intended repository and lab environment.; Tests finish before publication.; Running revision and digest match the intended release.; Rollback evidence and cleanup status are recorded. |
| 20 | 760–805 | Solution expected behavior | OIDC trust is restricted to the intended repository and lab environment.; Tests finish before publication.; Running revision and digest match the intended release.; Rollback evidence and cleanup status are recorded. |
| 21 | 805–840 | Boundary and failure checks | OIDC trust is restricted to the intended repository and lab environment.; Tests finish before publication.; Running revision and digest match the intended release.; Rollback evidence and cleanup status are recorded. |
| 22 | 840–875 | Recap | Deliver a tested image using OIDC and verify or roll back the service. |
| 23 | 875–900 | Course completion and independent extension | You have been learning with Build with Posh. Keep learning. Keep building. Next: Course completion and independent extension. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Course completion and independent extension**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
