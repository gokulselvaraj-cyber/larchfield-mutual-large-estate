# Journey JE2-RateController.get: GET /rates/{product}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `RateController.get` | `policy-service/src/main/java/com/larchfield/policy/web/RateController.java` | 22 | `policy-service/src/main/java/com/larchfield/policy/web/RateController.java` line 21 |
| 2 | `RateService.lookup` | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` | 35 | `policy-service/src/main/java/com/larchfield/policy/web/RateController.java` line 23 |
| 3 | `RateRepository.lookupProduct` | `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` | 36 | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` line 36 |

## Data

Reads: `rate_table`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `RateController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/RateController.java` near line 22. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `RateService.lookup`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` near line 35. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `RateRepository.lookupProduct`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` near line 36. The policy-team team keeps its unit tests next to the source and reviews every change to it.

