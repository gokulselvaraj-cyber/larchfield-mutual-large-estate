# Journey JE3-LegacyBrokerFeedConsumer: Consumer of broker.feed.v0

Application: Policy (Java). Owner: policy-team team. Entry kind: JE3.

## What happens

In this journey a message arrives on the topic and the consumer handles it. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `LegacyBrokerFeedConsumer.onMessage` | `policy-service/src/main/java/com/larchfield/policy/events/LegacyBrokerFeedConsumer.java` | 17 | `policy-service/src/main/java/com/larchfield/policy/events/LegacyBrokerFeedConsumer.java` line 16 |
| 2 | `PolicyService.find` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/events/LegacyBrokerFeedConsumer.java` line 18 |
| 3 | `PolicyRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 31 |

## Data

Reads: `policy`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

- `no-writer-in-read`

## Notes for the operator

Step 1, `LegacyBrokerFeedConsumer.onMessage`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/events/LegacyBrokerFeedConsumer.java` near line 17. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyService.find`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PolicyRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

