# Journey JE2-BeneficiaryController.create: POST /beneficiarys

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `BeneficiaryController.create` | `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` line 29 |
| 2 | `BeneficiaryService.create` | `policy-service/src/main/java/com/larchfield/policy/service/BeneficiaryService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` line 31 |
| 3 | `BeneficiaryRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/BeneficiaryRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/BeneficiaryService.java` line 26 |

## Data

Reads: nothing.

Writes: `beneficiary`.

## Hand-overs

- By `channel` on `ev.beneficiary.created` at `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` line 32: hands over to JE3-payments.consumers.on_ev_beneficiary_created.

## Known gaps

None.

## Notes for the operator

Step 1, `BeneficiaryController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/BeneficiaryController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `BeneficiaryService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/BeneficiaryService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `BeneficiaryRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/BeneficiaryRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

