# Journey JE3-EvRemittanceCreatedConsumer: Consumer of ev.remittance.created

Application: Policy (Java). Owner: policy-team team. Entry kind: JE3.

## What happens

In this journey a message arrives on the topic and the consumer handles it. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `EvRemittanceCreatedConsumer.onMessage` | `policy-service/src/main/java/com/larchfield/policy/events/EvRemittanceCreatedConsumer.java` | 17 | `policy-service/src/main/java/com/larchfield/policy/events/EvRemittanceCreatedConsumer.java` line 16 |
| 2 | `AuditTrail.recordConsumed` | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` | 32 | `policy-service/src/main/java/com/larchfield/policy/events/EvRemittanceCreatedConsumer.java` line 18 |
| 3 | `AuditRepository.insertConsumed` | `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` | 33 | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` line 33 |

## Data

Reads: nothing.

Writes: `audit_log`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `EvRemittanceCreatedConsumer.onMessage`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/events/EvRemittanceCreatedConsumer.java` near line 17. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `AuditTrail.recordConsumed`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` near line 32. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `AuditRepository.insertConsumed`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` near line 33. The policy-team team keeps its unit tests next to the source and reviews every change to it.

