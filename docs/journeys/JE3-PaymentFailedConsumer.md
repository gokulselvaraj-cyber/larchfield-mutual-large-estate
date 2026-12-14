# Journey JE3-PaymentFailedConsumer: Consumer of payment.failed

Application: Policy (Java). Owner: policy-team team. Entry kind: JE3.

## What happens

In this journey a message arrives on the topic and the consumer handles it. It has 4 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PaymentFailedConsumer.onMessage` | `policy-service/src/main/java/com/larchfield/policy/events/PaymentFailedConsumer.java` | 17 | `policy-service/src/main/java/com/larchfield/policy/events/PaymentFailedConsumer.java` line 16 |
| 2 | `PolicyService.flagLapse` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 64 | `policy-service/src/main/java/com/larchfield/policy/events/PaymentFailedConsumer.java` line 18 |
| 3 | `PolicyRepository.updateLapse` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 50 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 65 |
| 4 | `NotificationService.send` | `policy-service/src/main/java/com/larchfield/policy/service/NotificationService.java` | 15 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 66 |

## Data

Reads: nothing.

Writes: `policy`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `PaymentFailedConsumer.onMessage`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/events/PaymentFailedConsumer.java` near line 17. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyService.flagLapse`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 64. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PolicyRepository.updateLapse`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 50. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `NotificationService.send`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/NotificationService.java` near line 15. The policy-team team keeps its unit tests next to the source and reviews every change to it.

