# Day 49 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 49 of Java in Fifteen Minutes with Build with Posh. Today, save and retrieve application records across restarts.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Persisting Data with Spring Data JPA | Welcome to Day 49 of Java in Fifteen Minutes with Build with Posh. Today: Save and retrieve application records across restarts. |
| 2 | 30–70 | Learning objectives | Save and retrieve application records across restarts. |
| 3 | 70–115 | Where this fits | JPA maps an entity to a relational table, while a repository exposes storage operations. The entity is a normal class with a generated identifier and a protected no-argument constructor. It is separate from the request DTO and response record. |
| 4 | 115–180 | The core model | The application uses PostgreSQL and a supplied schema with a unique name constraint and valid-count checks. Hibernate validates the mapping instead of dropping and recreating the schema. Tests start real PostgreSQL and a fresh application context to verify records survive an application restart. Restarting the application is different from deleting the database. |
| 5 | 180–220 | Demo setup | Trace request DTO → service → repository → entity/table. |
| 6 | 220–265 | Trace request DTO → service → repository → entity/table. | Register an application and verify its row. |
| 7 | 265–305 | Read the input | Restart the application using the same database and retrieve the saved record. |
| 8 | 305–350 | Trace the operation | Trace request DTO → service → repository → entity/table. |
| 9 | 350–390 | Register an application and verify its row. | Register an application and verify its row. |
| 10 | 390–435 | Inspect the result | Restart the application using the same database and retrieve the saved record. |
| 11 | 435–480 | Change one value | Trace request DTO → service → repository → entity/table. |
| 12 | 480–515 | Demonstrate the common mistake | Register an application and verify its row. |
| 13 | 515–540 | Restore the working demo | Save and retrieve application records across restarts. |
| 14 | 540–560 | The challenge outcome | Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected. |
| 15 | 560–600 | Challenge acceptance criteria | Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected. |
| 16 | 600–645 | Hint: locate the change | Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected. |
| 17 | 645–685 | Hint: preserve the contract | Demonstrate persistent registration across an application restart, and verify that canonical duplicates are still rejected. |
| 18 | 685–720 | Challenge self-check | Registered application remains after restart.; Duplicate name returns 409.; Health checks include a database query. |
| 19 | 720–760 | Solution implementation | Registered application remains after restart.; Duplicate name returns 409.; Health checks include a database query. |
| 20 | 760–805 | Solution expected behavior | Registered application remains after restart.; Duplicate name returns 409.; Health checks include a database query. |
| 21 | 805–840 | Boundary and failure checks | Registered application remains after restart.; Duplicate name returns 409.; Health checks include a database query. |
| 22 | 840–875 | Recap | Save and retrieve application records across restarts. |
| 23 | 875–900 | Deployment Manager REST API | You have been learning with Build with Posh. Keep learning. Keep building. Next: Deployment Manager REST API. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Deployment Manager REST API**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
