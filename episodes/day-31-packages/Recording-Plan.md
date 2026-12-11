# Day 31 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 31 of Java in Fifteen Minutes with Build with Posh. Today, organize classes into packages and use imports.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Java Packages | Welcome to Day 31 of Java in Fifteen Minutes with Build with Posh. Today: Organize classes into packages and use imports. |
| 2 | 30–70 | Learning objectives | Organize classes into packages and use imports. |
| 3 | 70–115 | Where this fits | A package gives related Java types a namespace. Its declaration is the first source statement, and its path mirrors the directory below src/main/java. An import lets another file use a public type's short name. It does not copy the class or make an inaccessible member public. |
| 4 | 115–180 | The core model | The demo keeps Main as the entry point and moves Application and SummaryService into named packages. Main constructs the model and calls the public summary operation. The console result stays the same after organization changes. This lesson reorganizes familiar behavior; it does not introduce a framework. |
| 5 | 180–220 | Demo setup | Trace Main → Application → SummaryService and predict booking-api -> QA. |
| 6 | 220–265 | Trace Main → Application → SummaryService and predict booking-api -> QA. | Match each package declaration to its source directory. |
| 7 | 265–305 | Read the input | Compile the Maven project and run Main; compare the output before and after the move. |
| 8 | 305–350 | Trace the operation | Trace Main → Application → SummaryService and predict booking-api -> QA. |
| 9 | 350–390 | Match each package declaration to its source directory. | Match each package declaration to its source directory. |
| 10 | 390–435 | Inspect the result | Compile the Maven project and run Main; compare the output before and after the move. |
| 11 | 435–480 | Change one value | Trace Main → Application → SummaryService and predict booking-api -> QA. |
| 12 | 480–515 | Demonstrate the common mistake | Match each package declaration to its source directory. |
| 13 | 515–540 | Restore the working demo | Organize classes into packages and use imports. |
| 14 | 540–560 | The challenge outcome | Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application. |
| 15 | 560–600 | Challenge acceptance criteria | Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application. |
| 16 | 600–645 | Hint: locate the change | Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application. |
| 17 | 645–685 | Hint: preserve the contract | Move the environment enum into com.buildwithposh.environment. Import it in Main and use Environment.QA.name() when creating the application. |
| 18 | 685–720 | Challenge self-check | Environment.java has the matching package declaration.; Main imports the enum rather than duplicating it.; Console output remains booking-api -> QA. |
| 19 | 720–760 | Solution implementation | Environment.java has the matching package declaration.; Main imports the enum rather than duplicating it.; Console output remains booking-api -> QA. |
| 20 | 760–805 | Solution expected behavior | Environment.java has the matching package declaration.; Main imports the enum rather than duplicating it.; Console output remains booking-api -> QA. |
| 21 | 805–840 | Boundary and failure checks | Environment.java has the matching package declaration.; Main imports the enum rather than duplicating it.; Console output remains booking-api -> QA. |
| 22 | 840–875 | Recap | Organize classes into packages and use imports. |
| 23 | 875–900 | Access Across Packages | You have been learning with Build with Posh. Keep learning. Keep building. Next: Access Across Packages. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Access Across Packages**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
