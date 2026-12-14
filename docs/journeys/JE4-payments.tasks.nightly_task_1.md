# Journey JE4-payments.tasks.nightly_task_1: Celery beat nightly_task_1

Application: Payments (Python). Owner: payments-team team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.tasks.nightly_task_1` | `payments-service/payments/tasks.py` | 17 | `payments-service/payments/tasks.py` line 29 |
| 2 | `payments.payments.sweep` | `payments-service/payments/payments.py` | 37 | `payments-service/payments/tasks.py` line 18 |

## Data

Reads: `payment`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.tasks.nightly_task_1`: check the log of this step first when the journey fails; it sits in `payments-service/payments/tasks.py` near line 17. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.payments.sweep`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 37. The payments-team team keeps its unit tests next to the source and reviews every change to it.

