# Journey JE2-CustomerController.policies: GET /customers/{id}/policies

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CustomerController.policies` | `policy-service/src/main/java/com/larchfield/policy/web/CustomerController.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/CustomerController.java` line 23 |
| 2 | `PolicyRepository.findByCustomer` | `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` | 54 | `policy-service/src/main/java/com/larchfield/policy/web/CustomerController.java` line 25 |

## Data

Reads: `policy`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

- `called-service-not-in-read`

## Notes for the operator

Step 1, `CustomerController.policies`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/CustomerController.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyRepository.findByCustomer`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/PolicyRepository.java` near line 54. The policy-team team keeps its unit tests next to the source and reviews every change to it.

