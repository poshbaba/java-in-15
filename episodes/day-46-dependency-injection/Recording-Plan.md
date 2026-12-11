# Day 46 recording handoff

**Written-stage storyboard, not a generated voice-over or measured recording.** Expand the speaking cues into the final narration during media production; do not read file names, timing labels or editorial directions aloud.

Use Adam — Engaging, Friendly and Bright, established settings. Preserve the navy/amber style, readable code, 23 teaching slides, and two hidden full-program reference slides. The final media contract remains 15:00, 1920×1080, 30 fps, with measured speech timings, embedded narration and automatic transitions.

## Opening wording

“Welcome to Day 46 of Java in Fifteen Minutes with Build with Posh. Today, receive Spring-managed services through constructors.”

## Teaching slides

| Slide | Planned seconds | Heading | Screen and speaking cue |
|---|---|---|---|
| 1 | 0–30 | Constructor Dependency Injection | Welcome to Day 46 of Java in Fifteen Minutes with Build with Posh. Today: Receive Spring-managed services through constructors. |
| 2 | 30–70 | Learning objectives | Receive Spring-managed services through constructors. |
| 3 | 70–115 | Where this fits | Constructor injection makes required dependencies explicit. Spring creates a service bean and supplies it when constructing the controller. The controller stores the dependency in a final field and uses it for incoming requests. |
| 4 | 115–180 | The core model | The demo applies this to ApplicationService. The solution adds DeploymentService and a deployment-status controller as a second example. There is no manual new DeploymentService inside the controller. This is separate from a deployment operation: the status message only confirms that the injected service can be called. |
| 5 | 180–220 | Demo setup | Locate Service on the application service and its controller constructor. |
| 6 | 220–265 | Locate Service on the application service and its controller constructor. | Trace how the controller obtains its required dependency. |
| 7 | 265–305 | Read the input | Add the second service/controller pair and call /deployment-status. |
| 8 | 305–350 | Trace the operation | Locate Service on the application service and its controller constructor. |
| 9 | 350–390 | Trace how the controller obtains its required dependency. | Trace how the controller obtains its required dependency. |
| 10 | 390–435 | Inspect the result | Add the second service/controller pair and call /deployment-status. |
| 11 | 435–480 | Change one value | Locate Service on the application service and its controller constructor. |
| 12 | 480–515 | Demonstrate the common mistake | Trace how the controller obtains its required dependency. |
| 13 | 515–540 | Restore the working demo | Receive Spring-managed services through constructors. |
| 14 | 540–560 | The challenge outcome | Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor. |
| 15 | 560–600 | Challenge acceptance criteria | Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor. |
| 16 | 600–645 | Hint: locate the change | Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor. |
| 17 | 645–685 | Hint: preserve the contract | Create a Spring-managed DeploymentService and inject it into DeploymentController through the constructor. |
| 18 | 685–720 | Challenge self-check | Application routes still work.; GET /deployment-status returns Simulation ready.; The controller receives its service rather than constructing it. |
| 19 | 720–760 | Solution implementation | Application routes still work.; GET /deployment-status returns Simulation ready.; The controller receives its service rather than constructing it. |
| 20 | 760–805 | Solution expected behavior | Application routes still work.; GET /deployment-status returns Simulation ready.; The controller receives its service rather than constructing it. |
| 21 | 805–840 | Boundary and failure checks | Application routes still work.; GET /deployment-status returns Simulation ready.; The controller receives its service rather than constructing it. |
| 22 | 840–875 | Recap | Receive Spring-managed services through constructors. |
| 23 | 875–900 | Consistent API Error Responses | You have been learning with Build with Posh. Keep learning. Keep building. Next: Consistent API Error Responses. |

## Hidden references

- Slide 24: full runnable demo reference, with all supporting source files available from demo/.
- Slide 25: full runnable solution reference, with all supporting source files available from solution/.
- Multi-file applications must retain the supporting-file references; do not present an isolated fragment as the whole runnable project.
- Keep both reference slides outside the narrated/exported lesson.

## Branded closing

“You've been learning with Build with Posh. Keep learning. Keep building.”

Next lesson: **Consistent API Error Responses**. Day 60 closes the course; it does not promise an unplanned Day 61 episode.

## Media-stage checks still required

Generate and compare the full narration, measure its timings, inspect all rendered slides, verify clipping/silence and the closing, synchronize, render and validate the 15-minute MP4, then upload privately only when instructed to proceed with media production. No media-stage completion is claimed by this package.
