# Journey JE11-ledger-worker: Compose command python -m payments.worker

Application: Payments (Python). Owner: payments-team team. Entry kind: JE11.

## What happens

In this journey the container starts and runs its start command. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `COMPOSE:ledger-worker` | `docker-compose.yml` | 14 | `docker-compose.yml` line 14 |
| 2 | `payments.worker.main` | `payments-service/payments/worker.py` | 4 | `docker-compose.yml` line 16 |

## Data

Reads: nothing.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `COMPOSE:ledger-worker`: check the log of this step first when the journey fails; it sits in `docker-compose.yml` near line 14. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.worker.main`: check the log of this step first when the journey fails; it sits in `payments-service/payments/worker.py` near line 4. The payments-team team keeps its unit tests next to the source and reviews every change to it.

