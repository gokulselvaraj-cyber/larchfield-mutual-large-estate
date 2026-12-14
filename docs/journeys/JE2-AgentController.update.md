# Journey JE2-AgentController.update: PUT /agents/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `AgentController.update` | `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` line 36 |
| 2 | `AgentService.update` | `policy-service/src/main/java/com/larchfield/policy/service/AgentService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` line 38 |
| 3 | `AgentRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/AgentRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/AgentService.java` line 31 |

## Data

Reads: nothing.

Writes: `agent`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `AgentController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `AgentService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/AgentService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `AgentRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/AgentRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

