# Journey JE2-PolicyController.issue: POST /policies

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 10 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PolicyController.issue` | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` | 36 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 35 |
| 2 | `PolicyValidator.validateIssue` | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 37 |
| 3 | `CoverageRules.check` | `policy-service/src/main/java/com/larchfield/policy/rules/CoverageRules.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` line 21 |
| 4 | `WeatherRiskRule.score` | `policy-service/src/main/java/com/larchfield/policy/rules/WeatherRiskRule.java` | 15 | `policy-service/src/main/java/com/larchfield/policy/rules/CoverageRules.java` line 25 |
| 5 | `PolicyService.issue` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 35 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 38 |
| 6 | `NumberAllocator.next` | `policy-service/src/main/java/com/larchfield/policy/service/NumberAllocator.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 36 |
| 7 | `RateService.priceIssue` | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 37 |
| 8 | `RateRepository.lookupIssue` | `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` line 21 |
| 9 | `PolicyRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 38 |
| 10 | `CoverageRepository.insertAll` | `policy-service/src/main/java/com/larchfield/policy/repo/CoverageRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 39 |

## Data

Reads: `rate_table`.

Writes: `number_seq`, `policy`, `coverage`.

## Hand-overs

- By `channel` on `policy.issued` at `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 39: hands over to JE3-payments.consumers.on_policy_issued.

## Known gaps

None.

## Notes for the operator

Step 1, `PolicyController.issue`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` near line 36. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyValidator.validateIssue`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CoverageRules.check`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/rules/CoverageRules.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `WeatherRiskRule.score`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/rules/WeatherRiskRule.java` near line 15. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 5, `PolicyService.issue`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 35. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 6, `NumberAllocator.next`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/NumberAllocator.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 7, `RateService.priceIssue`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 8, `RateRepository.lookupIssue`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 9, `PolicyRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 10, `CoverageRepository.insertAll`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/CoverageRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

