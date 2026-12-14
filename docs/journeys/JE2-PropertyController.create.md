# Journey JE2-PropertyController.create: POST /propertys

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PropertyController.create` | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 29 |
| 2 | `PropertyService.create` | `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 31 |
| 3 | `PropertyRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/PropertyRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` line 26 |

## Data

Reads: nothing.

Writes: `property`.

## Hand-overs

- By `channel` on `ev.property.created` at `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 32: hands over to JE3-payments.consumers.on_ev_property_created.

## Known gaps

None.

## Notes for the operator

Step 1, `PropertyController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PropertyService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PropertyRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PropertyRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

