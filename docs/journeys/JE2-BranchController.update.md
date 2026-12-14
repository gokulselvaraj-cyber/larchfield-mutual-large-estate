# Journey JE2-BranchController.update: PUT /branchs/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `BranchController.update` | `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` line 36 |
| 2 | `BranchService.update` | `policy-service/src/main/java/com/larchfield/policy/service/BranchService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` line 38 |
| 3 | `BranchRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/BranchRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/BranchService.java` line 31 |

## Data

Reads: nothing.

Writes: `branch`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `BranchController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `BranchService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/BranchService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `BranchRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/BranchRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

