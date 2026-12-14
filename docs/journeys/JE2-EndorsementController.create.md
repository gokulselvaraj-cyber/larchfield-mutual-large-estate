# Journey JE2-EndorsementController.create: POST /endorsements

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 6 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `EndorsementController.create` | `policy-service/src/main/java/com/larchfield/policy/web/EndorsementController.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/web/EndorsementController.java` line 25 |
| 2 | `PolicyValidator.validateEndorsement` | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` | 42 | `policy-service/src/main/java/com/larchfield/policy/web/EndorsementController.java` line 27 |
| 3 | `EndorsementService.apply` | `policy-service/src/main/java/com/larchfield/policy/service/EndorsementService.java` | 22 | `policy-service/src/main/java/com/larchfield/policy/web/EndorsementController.java` line 28 |
| 4 | `PolicyRepository.updateEndorsement` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 42 | `policy-service/src/main/java/com/larchfield/policy/service/EndorsementService.java` line 23 |
| 5 | `AuditTrail.recordEndorsement` | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` | 28 | `policy-service/src/main/java/com/larchfield/policy/service/EndorsementService.java` line 24 |
| 6 | `AuditRepository.insertEndorsement` | `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` | 29 | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` line 29 |

## Data

Reads: nothing.

Writes: `policy`, `audit_log`.

## Hand-overs

- By `channel` on `policy.endorsed` at `policy-service/src/main/java/com/larchfield/policy/web/EndorsementController.java` line 29: hands over to JE3-EndorsementAuditConsumer.

## Known gaps

None.

## Notes for the operator

Step 1, `EndorsementController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/EndorsementController.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyValidator.validateEndorsement`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` near line 42. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `EndorsementService.apply`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/EndorsementService.java` near line 22. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `PolicyRepository.updateEndorsement`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 42. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 5, `AuditTrail.recordEndorsement`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` near line 28. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 6, `AuditRepository.insertEndorsement`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` near line 29. The policy-team team keeps its unit tests next to the source and reviews every change to it.

