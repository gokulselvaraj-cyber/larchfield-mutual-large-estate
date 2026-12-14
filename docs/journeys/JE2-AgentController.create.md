# Journey JE2-AgentController.create: POST /agents

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `AgentController.create` | `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` line 29 |
| 2 | `AgentService.create` | `policy-service/src/main/java/com/larchfield/policy/service/AgentService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` line 31 |
| 3 | `AgentRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/AgentRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/AgentService.java` line 26 |

## Data

Reads: nothing.

Writes: `agent`.

## Hand-overs

- By `channel` on `ev.agent.created` at `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` line 32: hands over to JE3-payments.consumers.on_ev_agent_created.

## Known gaps

None.

## Notes for the operator

Step 1, `AgentController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/AgentController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `AgentService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/AgentService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `AgentRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/AgentRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

