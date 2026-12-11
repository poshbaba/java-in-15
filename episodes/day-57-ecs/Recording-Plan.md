# Day 57 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 57 of Java in Fifteen Minutes with Build with Posh. Today, deploy and verify the image in ECS Fargate.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Run Java on Amazon ECS | Welcome to Day 57 of Java in Fifteen Minutes with Build with Posh. Today: Deploy and verify the image in ECS Fargate. |
| 2 | 30–70 | Learning objectives | Deploy and verify the image in ECS Fargate. |
| 3 | 70–115 | Where this fits | An ECS task definition describes the container, resources, roles, secrets and health command. A service maintains a desired task count using that definition. Publishing an ECR image alone does not tell the service to run it. |
| 4 | 115–180 | The core model | The deployment script reads the current definition, replaces the api image with the selected digest, registers a new revision and updates the service. After the stability wait it checks the exact revision and HEALTHY status. This matters because a circuit-breaker rollback can leave a stable service running the old revision. A stability wait alone is insufficient proof of a successful release. |
| 5 | 180–220 | Demo setup | Inspect the existing task definition and image digest. |
| 6 | 220–265 | Inspect the existing task definition and image digest. | Deploy a new revision to the prepared lab service. |
| 7 | 265–305 | Read the input | Verify selected revision and container health, then call the API from the trusted workstation. |
| 8 | 305–350 | Trace the operation | Inspect the existing task definition and image digest. |
| 9 | 350–390 | Deploy a new revision to the prepared lab service. | Deploy a new revision to the prepared lab service. |
| 10 | 390–435 | Inspect the result | Verify selected revision and container health, then call the API from the trusted workstation. |
| 11 | 435–480 | Change one value | Inspect the existing task definition and image digest. |
| 12 | 480–515 | Demonstrate the common mistake | Deploy a new revision to the prepared lab service. |
| 13 | 515–540 | Restore the working demo | Deploy and verify the image in ECS Fargate. |
| 14 | 540–560 | The challenge outcome | Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback. |
| 15 | 560–600 | Challenge acceptance criteria | Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback. |
| 16 | 600–645 | Hint: locate the change | Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback. |
| 17 | 645–685 | Hint: preserve the contract | Deploy a second application image and demonstrate that the exact new revision is healthy. Save the previous revision for rollback. |
| 18 | 685–720 | Challenge self-check | Desired task count is one.; The selected definition is the intended new revision.; Container health is HEALTHY.; The trusted workstation can verify the API. |
| 19 | 720–760 | Solution implementation | Desired task count is one.; The selected definition is the intended new revision.; Container health is HEALTHY.; The trusted workstation can verify the API. |
| 20 | 760–805 | Solution expected behavior | Desired task count is one.; The selected definition is the intended new revision.; Container health is HEALTHY.; The trusted workstation can verify the API. |
| 21 | 805–840 | Boundary and failure checks | Desired task count is one.; The selected definition is the intended new revision.; Container health is HEALTHY.; The trusted workstation can verify the API. |
| 22 | 840–875 | Recap | Deploy and verify the image in ECS Fargate. |
| 23 | 875–900 | CI/CD Pipeline Design | You have been learning with Build with Posh. Keep learning. Keep building. Next: CI/CD Pipeline Design. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **CI/CD Pipeline Design**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
