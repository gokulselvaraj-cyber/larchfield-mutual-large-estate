# Journey JE2-PropertyController.update: PUT /propertys/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PropertyController.update` | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 36 |
| 2 | `PropertyService.update` | `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 38 |
| 3 | `PropertyRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/PropertyRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` line 31 |

## Data

Reads: nothing.

Writes: `property`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `PropertyController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PropertyService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PropertyRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PropertyRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

