# Journey JE2-PolicyController.cancel: POST /policies/{id}/cancel

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 8 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PolicyController.cancel` | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` | 58 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 57 |
| 2 | `RateService.refundQuote` | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` | 40 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 59 |
| 3 | `DocumentService.issueCancellation` | `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 60 |
| 4 | `DocumentRepository.insertCancellation` | `policy-service/src/main/java/com/larchfield/policy/repo/DocumentRepository.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` line 25 |
| 5 | `PolicyService.cancel` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 54 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 61 |
| 6 | `PolicyRepository.updateCancellation` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 38 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 55 |
| 7 | `AuditTrail.recordCancel` | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 56 |
| 8 | `AuditRepository.insertCancel` | `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` line 25 |

## Data

Reads: nothing.

Writes: `policy_document`, `policy`, `audit_log`.

## Hand-overs

- By `channel` on `policy.cancelled` at `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 62: hands over to JE3-payments.consumers.on_policy_cancelled.

## Known gaps

None.

## Notes for the operator

Step 1, `PolicyController.cancel`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` near line 58. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `RateService.refundQuote`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` near line 40. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `DocumentService.issueCancellation`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `DocumentRepository.insertCancellation`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/DocumentRepository.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 5, `PolicyService.cancel`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 54. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 6, `PolicyRepository.updateCancellation`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 38. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 7, `AuditTrail.recordCancel`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 8, `AuditRepository.insertCancel`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

