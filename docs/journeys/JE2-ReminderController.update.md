# Journey JE2-ReminderController.update: PUT /reminders/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `ReminderController.update` | `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` line 36 |
| 2 | `ReminderService.update` | `policy-service/src/main/java/com/larchfield/policy/service/ReminderService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` line 38 |
| 3 | `ReminderRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/ReminderRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/ReminderService.java` line 31 |

## Data

Reads: nothing.

Writes: `reminder`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `ReminderController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `ReminderService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/ReminderService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `ReminderRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/ReminderRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

