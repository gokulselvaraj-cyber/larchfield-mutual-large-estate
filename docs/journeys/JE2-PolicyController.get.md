# Journey JE2-PolicyController.get: GET /policies/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `PolicyController.get` | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 29 |
| 2 | `PolicyService.find` | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` line 31 |
| 3 | `PolicyRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` line 31 |

## Data

Reads: `policy`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `PolicyController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/PolicyController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyService.find`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/PolicyService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `PolicyRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

