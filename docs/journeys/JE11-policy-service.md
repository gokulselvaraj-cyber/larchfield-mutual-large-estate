# Journey JE11-policy-service: Dockerfile java -jar policy-service.jar

Application: Policy (Java). Owner: policy-team team. Entry kind: JE11.

## What happens

In this journey the container starts and runs its start command. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `DOCKER:policy-service` | `policy-service/Dockerfile` | 4 | `policy-service/Dockerfile` line 4 |
| 2 | `PolicyServiceApplication.main` | `policy-service/src/main/java/com/larchfield/policy/PolicyServiceApplication.java` | 10 | `policy-service/Dockerfile` line 4 |

## Data

Reads: nothing.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `DOCKER:policy-service`: check the log of this step first when the journey fails; it sits in `policy-service/Dockerfile` near line 4. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyServiceApplication.main`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/PolicyServiceApplication.java` near line 10. The policy-team team keeps its unit tests next to the source and reviews every change to it.

