# Journey JE3-PaymentReceivedConsumer: Consumer of payment.received

Application: Policy (Java). Owner: policy-team team. Entry kind: JE3.

## What happens

In this journey a message arrives on the topic and the consumer handles it. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PaymentReceivedConsumer.onMessage` | `policy-service/src/main/java/com/larchfield/policy/events/PaymentReceivedConsumer.java` | 17 | `policy-service/src/main/java/com/larchfield/policy/events/PaymentReceivedConsumer.java` line 16 |
| 2 | `PolicyService.markPaid` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 60 | `policy-service/src/main/java/com/larchfield/policy/events/PaymentReceivedConsumer.java` line 18 |
| 3 | `PolicyRepository.updatePaid` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 46 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 61 |

## Data

Reads: nothing.

Writes: `policy`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `PaymentReceivedConsumer.onMessage`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/events/PaymentReceivedConsumer.java` near line 17. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyService.markPaid`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 60. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PolicyRepository.updatePaid`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 46. The policy-team team keeps its unit tests next to the source and reviews every change to it.

