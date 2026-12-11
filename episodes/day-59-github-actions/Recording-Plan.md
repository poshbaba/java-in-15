# Day 59 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 59 of Java in Fifteen Minutes with Build with Posh. Today, automate tests and packaging and demonstrate a blocked build.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Build and Test Java with GitHub Actions | Welcome to Day 59 of Java in Fifteen Minutes with Build with Posh. Today: Automate tests and packaging and demonstrate a blocked build. |
| 2 | 30–70 | Learning objectives | Automate tests and packaging and demonstrate a blocked build. |
| 3 | 70–115 | Where this fits | GitHub Actions runs a workflow in response to repository events. The Java verification workflow has read-only repository permissions, checks out source, selects Java 21, and runs Maven clean verify. Pull requests can execute tests without receiving AWS deployment credentials. |
| 4 | 115–180 | The core model | The workflow belongs in .github/workflows when the package root is placed in a repository. Its action references are pinned to verified commits. The challenge introduces an intentional test assertion failure and observes a nonzero Maven result. Undo the deliberate change before submitting the passing version. |
| 5 | 180–220 | Demo setup | Read workflow events, permissions and job steps. |
| 6 | 220–265 | Read workflow events, permissions and job steps. | Run the equivalent Maven command locally. |
| 7 | 265–305 | Read the input | Commit a temporary failing assertion on a branch and inspect the workflow result, then repair it. |
| 8 | 305–350 | Trace the operation | Read workflow events, permissions and job steps. |
| 9 | 350–390 | Run the equivalent Maven command locally. | Run the equivalent Maven command locally. |
| 10 | 390–435 | Inspect the result | Commit a temporary failing assertion on a branch and inspect the workflow result, then repair it. |
| 11 | 435–480 | Change one value | Read workflow events, permissions and job steps. |
| 12 | 480–515 | Demonstrate the common mistake | Run the equivalent Maven command locally. |
| 13 | 515–540 | Restore the working demo | Automate tests and packaging and demonstrate a blocked build. |
| 14 | 540–560 | The challenge outcome | Demonstrate one failed build caused by a test and one passing build after correction. |
| 15 | 560–600 | Challenge acceptance criteria | Demonstrate one failed build caused by a test and one passing build after correction. |
| 16 | 600–645 | Hint: locate the change | Demonstrate one failed build caused by a test and one passing build after correction. |
| 17 | 645–685 | Hint: preserve the contract | Demonstrate one failed build caused by a test and one passing build after correction. |
| 18 | 685–720 | Challenge self-check | The failure is caused by an intentional assertion, not missing setup.; The repaired build passes.; No AWS credentials are required for this CI job. |
| 19 | 720–760 | Solution implementation | The failure is caused by an intentional assertion, not missing setup.; The repaired build passes.; No AWS credentials are required for this CI job. |
| 20 | 760–805 | Solution expected behavior | The failure is caused by an intentional assertion, not missing setup.; The repaired build passes.; No AWS credentials are required for this CI job. |
| 21 | 805–840 | Boundary and failure checks | The failure is caused by an intentional assertion, not missing setup.; The repaired build passes.; No AWS credentials are required for this CI job. |
| 22 | 840–875 | Recap | Automate tests and packaging and demonstrate a blocked build. |
| 23 | 875–900 | Automated Java Delivery to AWS | You have been learning with Build with Posh. Keep learning. Keep building. Next: Automated Java Delivery to AWS. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Automated Java Delivery to AWS**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
