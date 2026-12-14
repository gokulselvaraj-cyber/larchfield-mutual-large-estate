# Journey JE2-SurchargeController.get: GET /surcharges/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `SurchargeController.get` | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 23 |
| 2 | `SurchargeService.find` | `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 25 |
| 3 | `SurchargeRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/SurchargeRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` line 21 |

## Data

Reads: `surcharge`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `SurchargeController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `SurchargeService.find`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `SurchargeRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/SurchargeRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

