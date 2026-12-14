# Journey JE4-MaintenanceJobs.task4: @Scheduled 0 21 6 * * *

Application: Policy (Java). Owner: policy-team team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `MaintenanceJobs.task4` | `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` | 33 | `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` line 32 |
| 2 | `PolicyRepository.findDueForRenewal` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 59 | `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` line 34 |

## Data

Reads: `policy`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `MaintenanceJobs.task4`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/jobs/MaintenanceJobs.java` near line 33. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyRepository.findDueForRenewal`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 59. The policy-team team keeps its unit tests next to the source and reviews every change to it.

