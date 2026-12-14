# Journey JE2-TerritoryController.get: GET /territorys/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TerritoryController.get` | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 23 |
| 2 | `TerritoryService.find` | `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 25 |
| 3 | `TerritoryRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/TerritoryRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` line 21 |

## Data

Reads: `territory`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `TerritoryController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `TerritoryService.find`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `TerritoryRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/TerritoryRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

