# Journey JE2-BeneficiaryController.update: PUT /beneficiarys/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `BeneficiaryController.update` | `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` line 36 |
| 2 | `BeneficiaryService.update` | `policy-service/src/main/java/com/larchfield/policy/service/BeneficiaryService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` line 38 |
| 3 | `BeneficiaryRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/BeneficiaryRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/BeneficiaryService.java` line 31 |

## Data

Reads: nothing.

Writes: `beneficiary`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `BeneficiaryController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `BeneficiaryService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/BeneficiaryService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `BeneficiaryRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/BeneficiaryRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

