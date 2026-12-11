# Release evidence worksheet

Status when delivered: **live lab not run**. Fill this only with observed execution results.

| Evidence | Record |
|---|---|
| Commit and branch | Not yet recorded |
| CI/delivery workflow URL | Not yet run |
| Test result | Local checkpoint suite passed; remote run pending |
| New image tag and digest | Not yet published |
| Previous verified task revision | Not yet recorded |
| New intended and actual task revision | Not yet deployed |
| Container health | Not yet observed in ECS |
| Trusted-workstation HTTP checks | Not yet run |
| Rollback target, image availability and result | Not yet rehearsed |
| Resource cleanup and residual storage | No resources created by package authoring |
| Region-specific cost estimate/actual | Must be recorded before/after authorized lab |

A stable service running an old task revision is not a successful new release. A rollback does not reverse database schema/data changes. Use compatible course updates and a previously verified image.
