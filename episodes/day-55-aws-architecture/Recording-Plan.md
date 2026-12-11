# Day 55 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 55 of Java in Fifteen Minutes with Build with Posh. Today, explain the scoped course lab before provisioning it.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | AWS Deployment Architecture | Welcome to Day 55 of Java in Fifteen Minutes with Build with Posh. Today: Explain the scoped course lab before provisioning it. |
| 2 | 30–70 | Learning objectives | Explain the scoped course lab before provisioning it. |
| 3 | 70–115 | Where this fits | The AWS lab separates image storage, application compute, database storage and delivery identity. ECR stores images. ECS Fargate runs the API task. RDS PostgreSQL stores records. Security groups allow the API only from a trusted workstation range and database traffic only from the task security group. |
| 4 | 115–180 | The core model | The supplied CloudFormation template is an explicit prerequisite lab, not an invisible setup step. It starts with zero API tasks until an image exists. RDS credentials are generated and managed through Secrets Manager. The task receives them at launch. A separate delivery role trusts the selected GitHub repository and lab environment through OIDC. |
| 5 | 180–220 | Demo setup | Trace workstation → API task → private RDS access. |
| 6 | 220–265 | Trace workstation → API task → private RDS access. | Locate image, execution role, task role and delivery role separately. |
| 7 | 265–305 | Read the input | Review costs, prerequisite OIDC provider, output names and deletion behavior. |
| 8 | 305–350 | Trace the operation | Trace workstation → API task → private RDS access. |
| 9 | 350–390 | Locate image, execution role, task role and delivery role separately. | Locate image, execution role, task role and delivery role separately. |
| 10 | 390–435 | Inspect the result | Review costs, prerequisite OIDC provider, output names and deletion behavior. |
| 11 | 435–480 | Change one value | Trace workstation → API task → private RDS access. |
| 12 | 480–515 | Demonstrate the common mistake | Locate image, execution role, task role and delivery role separately. |
| 13 | 515–540 | Restore the working demo | Explain the scoped course lab before provisioning it. |
| 14 | 540–560 | The challenge outcome | Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization. |
| 15 | 560–600 | Challenge acceptance criteria | Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization. |
| 16 | 600–645 | Hint: locate the change | Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization. |
| 17 | 645–685 | Hint: preserve the contract | Annotate the template with request flow, credential flow and the resources that incur charges. Do not provision without account authorization. |
| 18 | 685–720 | Challenge self-check | API ingress is a trusted /32.; RDS is not public and accepts only task-group traffic.; Initial desired count is zero.; Retained database snapshots and ECR images are included in cleanup planning. |
| 19 | 720–760 | Solution implementation | API ingress is a trusted /32.; RDS is not public and accepts only task-group traffic.; Initial desired count is zero.; Retained database snapshots and ECR images are included in cleanup planning. |
| 20 | 760–805 | Solution expected behavior | API ingress is a trusted /32.; RDS is not public and accepts only task-group traffic.; Initial desired count is zero.; Retained database snapshots and ECR images are included in cleanup planning. |
| 21 | 805–840 | Boundary and failure checks | API ingress is a trusted /32.; RDS is not public and accepts only task-group traffic.; Initial desired count is zero.; Retained database snapshots and ECR images are included in cleanup planning. |
| 22 | 840–875 | Recap | Explain the scoped course lab before provisioning it. |
| 23 | 875–900 | Publish an Image to Amazon ECR | You have been learning with Build with Posh. Keep learning. Keep building. Next: Publish an Image to Amazon ECR. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Publish an Image to Amazon ECR**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
