# Journey JE2-SurchargeController.create: POST /surcharges

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `SurchargeController.create` | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 29 |
| 2 | `SurchargeService.create` | `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 31 |
| 3 | `SurchargeRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/SurchargeRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` line 26 |

## Data

Reads: nothing.

Writes: `surcharge`.

## Hand-overs

- By `channel` on `ev.surcharge.created` at `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` line 32: hands over to JE3-payments.consumers.on_ev_surcharge_created.

## Known gaps

None.

## Notes for the operator

Step 1, `SurchargeController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/SurchargeController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `SurchargeService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/SurchargeService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `SurchargeRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/SurchargeRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

