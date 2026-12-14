# Journey JE4-MaintenanceJobs.task1: @Scheduled 0 0 3 * * *

Application: Policy (Java). Owner: policy-team team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `MaintenanceJobs.task1` | `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` | 18 | `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` line 17 |
| 2 | `PolicyRepository.findDueForRenewal` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 59 | `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` line 19 |

## Data

Reads: `policy`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `MaintenanceJobs.task1`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` near line 18. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyRepository.findDueForRenewal`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 59. The policy-team team keeps its unit tests next to the source and reviews every change to it.

