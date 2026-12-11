# Day 58 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 58 of Java in Fifteen Minutes with Build with Posh. Today, trace verification gates and artifact identity through delivery.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | CI/CD Pipeline Design | Welcome to Day 58 of Java in Fifteen Minutes with Build with Posh. Today: Trace verification gates and artifact identity through delivery. |
| 2 | 30–70 | Learning objectives | Trace verification gates and artifact identity through delivery. |
| 3 | 70–115 | Where this fits | A delivery pipeline has ordered stages and explicit failure gates. Tests verify behavior, packaging creates the application artifact, image building packages the runtime, publication records the image in ECR, and deployment selects it for ECS. Verification then checks the running result. |
| 4 | 115–180 | The core model | The same release identity must connect the tested commit and deployed image. Rebuilding unrelated source or deploying a mutable latest tag breaks that chain. The supplied pipeline description makes its order and stop-on-failure policy explicit. A local offline check can validate the policy, but it cannot prove a remote workflow has executed. |
| 5 | 180–220 | Demo setup | Trace the ordered stages in pipeline.json. |
| 6 | 220–265 | Trace the ordered stages in pipeline.json. | Insert a simulated failure before publication and stop later stages. |
| 7 | 265–305 | Read the input | Explain how commit, workflow run and image digest identify the release. |
| 8 | 305–350 | Trace the operation | Trace the ordered stages in pipeline.json. |
| 9 | 350–390 | Insert a simulated failure before publication and stop later stages. | Insert a simulated failure before publication and stop later stages. |
| 10 | 390–435 | Inspect the result | Explain how commit, workflow run and image digest identify the release. |
| 11 | 435–480 | Change one value | Trace the ordered stages in pipeline.json. |
| 12 | 480–515 | Demonstrate the common mistake | Insert a simulated failure before publication and stop later stages. |
| 13 | 515–540 | Restore the working demo | Trace verification gates and artifact identity through delivery. |
| 14 | 540–560 | The challenge outcome | Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check. |
| 15 | 560–600 | Challenge acceptance criteria | Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check. |
| 16 | 600–645 | Hint: locate the change | Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check. |
| 17 | 645–685 | Hint: preserve the contract | Create a failure table showing the last permitted stage for a failing test, image build, push, deployment or health check. |
| 18 | 685–720 | Challenge self-check | No deployment follows failed tests.; An unsuccessful health/revision check fails the release.; Artifact identity reaches the deployment stage. |
| 19 | 720–760 | Solution implementation | No deployment follows failed tests.; An unsuccessful health/revision check fails the release.; Artifact identity reaches the deployment stage. |
| 20 | 760–805 | Solution expected behavior | No deployment follows failed tests.; An unsuccessful health/revision check fails the release.; Artifact identity reaches the deployment stage. |
| 21 | 805–840 | Boundary and failure checks | No deployment follows failed tests.; An unsuccessful health/revision check fails the release.; Artifact identity reaches the deployment stage. |
| 22 | 840–875 | Recap | Trace verification gates and artifact identity through delivery. |
| 23 | 875–900 | Build and Test Java with GitHub Actions | You have been learning with Build with Posh. Keep learning. Keep building. Next: Build and Test Java with GitHub Actions. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Build and Test Java with GitHub Actions**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
