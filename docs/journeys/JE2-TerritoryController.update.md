# Journey JE2-TerritoryController.update: PUT /territorys/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TerritoryController.update` | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 36 |
| 2 | `TerritoryService.update` | `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 38 |
| 3 | `TerritoryRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/TerritoryRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` line 31 |

## Data

Reads: nothing.

Writes: `territory`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `TerritoryController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `TerritoryService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `TerritoryRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/TerritoryRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

