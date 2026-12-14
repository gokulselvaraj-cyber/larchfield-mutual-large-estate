# Journey JE2-SurchargeController.update: PUT /surcharges/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `SurchargeController.update` | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 36 |
| 2 | `SurchargeService.update` | `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 38 |
| 3 | `SurchargeRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/SurchargeRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` line 31 |

## Data

Reads: nothing.

Writes: `surcharge`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `SurchargeController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `SurchargeService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `SurchargeRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/SurchargeRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

