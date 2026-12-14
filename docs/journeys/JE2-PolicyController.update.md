# Journey JE2-PolicyController.update: PUT /policies/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 6 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PolicyController.update` | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` | 44 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 43 |
| 2 | `PolicyValidator.validateUpdate` | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` | 28 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 45 |
| 3 | `PolicyService.update` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 43 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 46 |
| 4 | `PolicyRepository.updateDetails` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 44 |
| 5 | `AuditTrail.recordUpdate` | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 45 |
| 6 | `AuditRepository.insertUpdate` | `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` line 21 |

## Data

Reads: nothing.

Writes: `policy`, `audit_log`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `PolicyController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` near line 44. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyValidator.validateUpdate`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` near line 28. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PolicyService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 43. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `PolicyRepository.updateDetails`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 5, `AuditTrail.recordUpdate`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/AuditTrail.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 6, `AuditRepository.insertUpdate`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/AuditRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

