# Day 56 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 56 of Java in Fifteen Minutes with Build with Posh. Today, publish and identify a versioned container image.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Publish an Image to Amazon ECR | Welcome to Day 56 of Java in Fifteen Minutes with Build with Posh. Today: Publish and identify a versioned container image. |
| 2 | 30–70 | Learning objectives | Publish and identify a versioned container image. |
| 3 | 70–115 | Where this fits | A registry image tag helps humans name a build, while a digest identifies its content. The lab repository uses immutable tags so a published version cannot silently point to a replacement. Build for the same CPU architecture as the task definition. |
| 4 | 115–180 | The core model | The push script obtains a short-lived ECR login token through the AWS CLI, verifies the application, builds the image, pushes its new version tag and reads the resulting digest. It does not create the repository or deploy a service; those responsibilities belong to the prerequisite lab and ECS lesson. |
| 5 | 180–220 | Demo setup | Read the repository URI from the lab stack outputs. |
| 6 | 220–265 | Read the repository URI from the lab stack outputs. | Set a new version tag and run the publication script. |
| 7 | 265–305 | Read the input | Record the returned digest and compare a second distinct version. |
| 8 | 305–350 | Trace the operation | Read the repository URI from the lab stack outputs. |
| 9 | 350–390 | Set a new version tag and run the publication script. | Set a new version tag and run the publication script. |
| 10 | 390–435 | Inspect the result | Record the returned digest and compare a second distinct version. |
| 11 | 435–480 | Change one value | Read the repository URI from the lab stack outputs. |
| 12 | 480–515 | Demonstrate the common mistake | Set a new version tag and run the publication script. |
| 13 | 515–540 | Restore the working demo | Publish and identify a versioned container image. |
| 14 | 540–560 | The challenge outcome | Publish a second version with a new immutable tag and record both identifiers. |
| 15 | 560–600 | Challenge acceptance criteria | Publish a second version with a new immutable tag and record both identifiers. |
| 16 | 600–645 | Hint: locate the change | Publish a second version with a new immutable tag and record both identifiers. |
| 17 | 645–685 | Hint: preserve the contract | Publish a second version with a new immutable tag and record both identifiers. |
| 18 | 685–720 | Challenge self-check | Each tag identifies an uploaded image.; A sha256 digest is recorded.; Reusing an immutable tag is treated as an error rather than overwritten. |
| 19 | 720–760 | Solution implementation | Each tag identifies an uploaded image.; A sha256 digest is recorded.; Reusing an immutable tag is treated as an error rather than overwritten. |
| 20 | 760–805 | Solution expected behavior | Each tag identifies an uploaded image.; A sha256 digest is recorded.; Reusing an immutable tag is treated as an error rather than overwritten. |
| 21 | 805–840 | Boundary and failure checks | Each tag identifies an uploaded image.; A sha256 digest is recorded.; Reusing an immutable tag is treated as an error rather than overwritten. |
| 22 | 840–875 | Recap | Publish and identify a versioned container image. |
| 23 | 875–900 | Run Java on Amazon ECS | You have been learning with Build with Posh. Keep learning. Keep building. Next: Run Java on Amazon ECS. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Run Java on Amazon ECS**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
