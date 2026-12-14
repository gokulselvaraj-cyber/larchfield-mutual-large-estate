# Journey JE2-PolicyController.renew: POST /policies/{id}/renew

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 7 steps; the order below is the order the code calls them, except where two calls sit on one line and their order is not stated.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PolicyController.renew` | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` | 51 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 50 |
| 2 | `RateService.reprice` | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 52 |
| 3 | `RateRepository.lookupReprice` | `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` | 31 | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` line 31 |
| 4 | `DocumentService.issueRenewal` | `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 52 |
| 5 | `DocumentRepository.insertRenewal` | `policy-service/src/main/java/com/larchfield/policy/repo/DocumentRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` line 21 |
| 6 | `PolicyService.renew` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 49 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 53 |
| 7 | `PolicyRepository.updateRenewal` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 34 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 50 |

## Data

Reads: `rate_table`.

Writes: `policy_document`, `policy`.

## Hand-overs

None.

## Known gaps

- `step-order-not-stated`

## Notes for the operator

Step 1, `PolicyController.renew`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` near line 51. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `RateService.reprice`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `RateRepository.lookupReprice`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` near line 31. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `DocumentService.issueRenewal`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 5, `DocumentRepository.insertRenewal`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/DocumentRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 6, `PolicyService.renew`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 49. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 7, `PolicyRepository.updateRenewal`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 34. The policy-team team keeps its unit tests next to the source and reviews every change to it.

