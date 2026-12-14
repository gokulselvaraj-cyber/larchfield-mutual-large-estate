# Journey JE2-PropertyController.get: GET /propertys/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PropertyController.get` | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 23 |
| 2 | `PropertyService.find` | `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` line 25 |
| 3 | `PropertyRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/PropertyRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` line 21 |

## Data

Reads: `property`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `PropertyController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PropertyController.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PropertyService.find`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PropertyService.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PropertyRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PropertyRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

