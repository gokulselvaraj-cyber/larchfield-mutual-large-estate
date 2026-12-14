# Journey JE2-TerritoryController.create: POST /territorys

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TerritoryController.create` | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 29 |
| 2 | `TerritoryService.create` | `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 31 |
| 3 | `TerritoryRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/TerritoryRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` line 26 |

## Data

Reads: nothing.

Writes: `territory`.

## Hand-overs

- By `channel` on `ev.territory.created` at `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` line 32: hands over to JE3-payments.consumers.on_ev_territory_created.

## Known gaps

None.

## Notes for the operator

Step 1, `TerritoryController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/TerritoryController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `TerritoryService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/TerritoryService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `TerritoryRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/TerritoryRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

