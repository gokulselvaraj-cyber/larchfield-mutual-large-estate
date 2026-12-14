# Journey JE2-BranchController.create: POST /branchs

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `BranchController.create` | `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` line 29 |
| 2 | `BranchService.create` | `policy-service/src/main/java/com/larchfield/policy/service/BranchService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` line 31 |
| 3 | `BranchRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/BranchRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/BranchService.java` line 26 |

## Data

Reads: nothing.

Writes: `branch`.

## Hand-overs

- By `channel` on `ev.branch.created` at `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` line 32: hands over to JE3-payments.consumers.on_ev_branch_created.

## Known gaps

None.

## Notes for the operator

Step 1, `BranchController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/BranchController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `BranchService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/BranchService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `BranchRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/BranchRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

