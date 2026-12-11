# Production guide

[Course homepage](../README.md) · [Curriculum](../docs/curriculum.md) · [Production contract](../PRODUCTION-CONTRACT.md) · [Written-package status](../STATUS.csv)

This is the current production standard for **Build with Posh / Java in 15 Minutes**. It supersedes historical production notes embedded in older lessons. Existing Days 1–30 teaching files and source code are preserved.

## Scope and completion labels

- **Written/source complete:** lesson explanation, objectives, scope, demo/lab, expected behavior, challenge, reference solution, instructor notes and recording plan exist.
- **Java verified:** the supplied project has passed its recorded Java checks.
- **Offline validated:** configuration, syntax or mock checks passed; this does not mean Docker, AWS or GitHub Actions ran.
- **Media complete:** narration, editable deck, synchronization and final video have actually been produced and verified.
- **Private upload:** saved privately for review; not a public release.
- **Published:** public visibility was explicitly confirmed.

Days 31–60 currently have completed written/source packages. Full voice-over scripts, generated narration, decks, videos and uploads remain separate production work. See [verification](../VERIFICATION.md) for exactly what was executed.

## Required recording format

| Section | Time |
|---|---|
| Hook | 00:00–00:30 |
| Concept | 00:30–03:00 |
| Demonstration | 03:00–09:00 |
| Guided challenge | 09:00–12:00 |
| Solution | 12:00–14:00 |
| Recap and branded closing | 14:00–15:00 |

The final MP4 must be **exactly 15:00, 1920×1080, 30 fps**. Earlier approximately 10–15-minute or 14:30 planning guidance is superseded. Preserve existing published assets rather than silently rebuilding them.

Use **23 teaching slides and two hidden full-program reference slides**. Keep reference slides outside the narrated lesson and video. Multi-file projects must retain all supporting source references so that a fragment is never presented as the complete runnable program.

## Teaching and pacing

Introduce one primary concept per episode. Respect prerequisites and the lesson's topic boundary. Explain the minimum required type, dependency or annotation when first used.

Demonstrate executable code or a clearly identified lab. Ask viewers to predict results, show the actual output, and explain a relevant beginner mistake. Keep intentional errors separate from the working example.

The challenge includes requirements, acceptance criteria, expected behavior and useful hints. Invite the viewer to pause. Larger exercises, installation and capstone implementation continue outside the recording; do not use long silent filler to meet the runtime.

Keep the established project policy: health ≥95% is Approved; ≥80% and <95% requires review; <80% is Rejected. Only Approved may produce SUCCESS in the simulation. The API records simulated deployments; the AWS pipeline deploys that course API itself.

## Adam narration

Use **Adam — Engaging, Friendly and Bright** in ElevenLabs, matching the established settings: Eleven v4, stability 0.5 and similarity 0.75. Do not invent a speed control that is unavailable in the interface. Adam supersedes the original personal-voice-clone plan.

- Generate logical sections so corrections can be replaced independently.
- Keep `[PAUSE]`, `[SCREEN]`, slide headings and editor directions out of the spoken text.
- Explain the code's meaning rather than reading punctuation character by character.
- Use a clear, approachable teaching delivery. The earlier 125–145 words-per-minute range is a pacing guide, not permission to rush technical material.
- Compare generated narration with the script for omissions, repetitions and technical wording.
- Check levels, clipping and unintended silence.
- Prefer script or narration revisions over substantial speed changes. Any necessary tempo processing must preserve pitch, and material adjustments must be reported.
- Use existing authorized generation credits only. Do not purchase more credits.

The closing must speak **Build with Posh**, **Keep learning. Keep building.**, and the correct next-episode signoff. Day 60 closes the planned course rather than promising an unplanned Day 61.

| On-screen term | Spoken form |
|---|---|
| Java | Jah-vuh |
| IntelliJ | in-TELL-ih-jay |
| int | int |
| boolean | BOO-lee-un |
| CPU / API | C-P-U / A-P-I |
| PROD | prod |
| cpuUsage | CPU usage |
| booking-api | booking API |
| System.out.println | print, or print to the console |

## Visuals and synchronization

Match the established navy/amber branding, Arial headings/body text, Menlo code and `{ P }` mark. Keep code readable at video size and inspect for clipping, overlap and incorrect syntax highlighting.

Use tested code and actual observed console/API results. Screen recordings or Remotion animations may support an episode, but do not claim they exist when the delivered video is a synchronized slide export.

Synchronize against measured speech timings. Embed narration and automatic slide transitions. Confirm continuous clip coverage, all 23 teaching slides and exclusion of the two hidden references. Chapters must come from final timings, not the initial storyboard.

## Required episode deliverables

1. Learning objectives, scope and continuity note.
2. Markdown README, runnable demo/lab and expected results.
3. Student challenge, acceptance criteria and reference solution.
4. Clearly labeled intentional errors where used.
5. Full narration script and voice instructions.
6. Editable deck and production timeline.
7. Generated narration and synchronized deck.
8. Final MP4.
9. Verification report and upload receipt.

A written recording plan is not the completed narration, deck or video.

## Verification before upload

- Compile/run relevant examples and check expected results, boundaries, failure paths and termination.
- Distinguish executed tests from offline or mocked checks.
- Verify spoken technical wording, brand closing and next lesson.
- Inspect every slide and the rendered transition boundaries.
- Verify complete audio and the exported duration, resolution and frame rate.
- Preserve original assets; save revised deliverables separately.
- Never edit, rename, move or delete synced reference material under `sources/`.
- Never report an unperformed check as passed.

## Private upload and release

The routine authorized production workflow ends at **PRIVATE FOR REVIEW**. Save the correct playlist, title, description, final measured chapters, relevant course links, English language, Education category, appropriate audience/promotion settings and AI-narration disclosure.

Verify those values after saving. Check HD processing, copyright and any Community Guidelines checks; explicitly report pending results.

Do not publish publicly without the creator's instruction. Do not purchase credits, provision billable AWS resources or change unrelated account settings as a routine production step. Provide concise progress updates and ask only when a real information, sign-in, permission or consequential-decision blocker prevents completion.

## Workflow templates

Files under [workflows/](../workflows/) are course examples. They are deliberately not installed under `.github/workflows/` by this content merge. A live CI/CD lab requires its documented repository/environment setup and authorization; publishing teaching files does not activate cloud delivery.
