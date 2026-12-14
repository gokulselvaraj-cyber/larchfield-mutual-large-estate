# Journey JE11-payments: Dockerfile python -m payments.main

Application: Payments (Python). Owner: payments-team team. Entry kind: JE11.

## What happens

In this journey the container starts and runs its start command. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `DOCKER:payments` | `payments-service/Dockerfile` | 6 | `payments-service/Dockerfile` line 6 |
| 2 | `payments.main.main` | `payments-service/payments/main.py` | 5 | `payments-service/Dockerfile` line 6 |

## Data

Reads: nothing.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `DOCKER:payments`: check the log of this step first when the journey fails; it sits in `payments-service/Dockerfile` near line 6. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.main.main`: check the log of this step first when the journey fails; it sits in `payments-service/payments/main.py` near line 5. The payments-team team keeps its unit tests next to the source and reviews every change to it.

