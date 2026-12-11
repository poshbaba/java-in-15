# Day 48 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 48 of Java in Fifteen Minutes with Build with Posh. Today, create and query relational application data.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | SQL with PostgreSQL | Welcome to Day 48 of Java in Fifteen Minutes with Build with Posh. Today: Create and query relational application data. |
| 2 | 30–70 | Learning objectives | Create and query relational application data. |
| 3 | 70–115 | Where this fits | PostgreSQL stores structured rows in tables. A primary key identifies a row, NOT NULL requires a value, and CHECK constraints reject invalid counts. SQL statements explicitly create, insert, update, select and delete data. |
| 4 | 115–180 | The core model | The script uses a disposable table named course_sql_applications. It inserts booking and payment, updates payment's healthy count, and selects a deterministic order. The solution adds an environment predicate. The Java launcher executes the SQL through JDBC; the lesson explains the SQL rather than treating JDBC setup as a new framework topic. |
| 5 | 180–220 | Demo setup | Inspect the table constraints before inserting rows. |
| 6 | 220–265 | Inspect the table constraints before inserting rows. | Run the demo and observe the updated payment count. |
| 7 | 265–305 | Read the input | Add WHERE environment=QA and verify the narrower result. |
| 8 | 305–350 | Trace the operation | Inspect the table constraints before inserting rows. |
| 9 | 350–390 | Run the demo and observe the updated payment count. | Run the demo and observe the updated payment count. |
| 10 | 390–435 | Inspect the result | Add WHERE environment=QA and verify the narrower result. |
| 11 | 435–480 | Change one value | Inspect the table constraints before inserting rows. |
| 12 | 480–515 | Demonstrate the common mistake | Run the demo and observe the updated payment count. |
| 13 | 515–540 | Restore the working demo | Create and query relational application data. |
| 14 | 540–560 | The challenge outcome | Select only QA applications after the same setup and update statements. |
| 15 | 560–600 | Challenge acceptance criteria | Select only QA applications after the same setup and update statements. |
| 16 | 600–645 | Hint: locate the change | Select only QA applications after the same setup and update statements. |
| 17 | 645–685 | Hint: preserve the contract | Select only QA applications after the same setup and update statements. |
| 18 | 685–720 | Challenge self-check | Only booking-api / QA / 20 / 19 is printed.; Duplicate primary keys are rejected.; Zero totals and healthy counts above total are rejected. |
| 19 | 720–760 | Solution implementation | Only booking-api / QA / 20 / 19 is printed.; Duplicate primary keys are rejected.; Zero totals and healthy counts above total are rejected. |
| 20 | 760–805 | Solution expected behavior | Only booking-api / QA / 20 / 19 is printed.; Duplicate primary keys are rejected.; Zero totals and healthy counts above total are rejected. |
| 21 | 805–840 | Boundary and failure checks | Only booking-api / QA / 20 / 19 is printed.; Duplicate primary keys are rejected.; Zero totals and healthy counts above total are rejected. |
| 22 | 840–875 | Recap | Create and query relational application data. |
| 23 | 875–900 | Persisting Data with Spring Data JPA | You have been learning with Build with Posh. Keep learning. Keep building. Next: Persisting Data with Spring Data JPA. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Persisting Data with Spring Data JPA**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
