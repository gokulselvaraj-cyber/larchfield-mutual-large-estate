# Journey JE2-CoverageController.list: GET /policies/{id}/coverages

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CoverageController.list` | `policy-service/src/main/java/com/larchfield/policy/web/CoverageController.java` | 22 | `policy-service/src/main/java/com/larchfield/policy/web/CoverageController.java` line 21 |
| 2 | `CoverageRepository.findByPolicy` | `policy-service/src/main/java/com/larchfield/policy/repo/CoverageRepository.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/CoverageController.java` line 23 |

## Data

Reads: `coverage`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `CoverageController.list`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/CoverageController.java` near line 22. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CoverageRepository.findByPolicy`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/CoverageRepository.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

