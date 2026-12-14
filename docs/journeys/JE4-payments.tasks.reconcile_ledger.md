# Journey JE4-payments.tasks.reconcile_ledger: Celery beat reconcile_ledger

Application: Payments (Python). Owner: payments-team team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.tasks.reconcile_ledger` | `payments-service/payments/tasks.py` | 11 | `payments-service/payments/tasks.py` line 28 |
| 2 | `payments.ledger.reconcile` | `payments-service/payments/ledger.py` | 16 | `payments-service/payments/tasks.py` line 12 |
| 3 | `payments.payments.sweep` | `payments-service/payments/payments.py` | 37 | `payments-service/payments/tasks.py` line 13 |

## Data

Reads: `ledger_entry`, `payment`.

Writes: `ledger_entry`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.tasks.reconcile_ledger`: check the log of this step first when the journey fails; it sits in `payments-service/payments/tasks.py` near line 11. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ledger.reconcile`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ledger.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `payments.payments.sweep`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 37. The payments-team team keeps its unit tests next to the source and reviews every change to it.

