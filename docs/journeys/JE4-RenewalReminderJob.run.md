# Journey JE4-RenewalReminderJob.run: @Scheduled 0 0 6 * * *

Application: Policy (Java). Owner: policy-team team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `RenewalReminderJob.run` | `policy-service/src/main/java/com/larchfield/policy/jobs/RenewalReminderJob.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/jobs/RenewalReminderJob.java` line 19 |
| 2 | `PolicyRepository.findDueForRenewal` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 59 | `policy-service/src/main/java/com/larchfield/policy/jobs/RenewalReminderJob.java` line 21 |
| 3 | `NotificationService.send` | `policy-service/src/main/java/com/larchfield/policy/service/NotificationService.java` | 15 | `policy-service/src/main/java/com/larchfield/policy/jobs/RenewalReminderJob.java` line 22 |

## Data

Reads: `policy`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `RenewalReminderJob.run`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/jobs/RenewalReminderJob.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyRepository.findDueForRenewal`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 59. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `NotificationService.send`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/NotificationService.java` near line 15. The policy-team team keeps its unit tests next to the source and reviews every change to it.

