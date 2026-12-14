# Journey JE2-ReminderController.create: POST /reminders

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `ReminderController.create` | `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` line 29 |
| 2 | `ReminderService.create` | `policy-service/src/main/java/com/larchfield/policy/service/ReminderService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` line 31 |
| 3 | `ReminderRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/ReminderRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/ReminderService.java` line 26 |

## Data

Reads: nothing.

Writes: `reminder`.

## Hand-overs

- By `channel` on `ev.reminder.created` at `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` line 32: hands over to JE3-payments.consumers.on_ev_reminder_created.

## Known gaps

None.

## Notes for the operator

Step 1, `ReminderController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/ReminderController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `ReminderService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/ReminderService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `ReminderRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/ReminderRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

