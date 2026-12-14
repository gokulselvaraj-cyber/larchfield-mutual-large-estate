# Journey JE2-payments.api.get_payment: GET /payments/{payment_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api.get_payment` | `payments-service/payments/api.py` | 27 | `payments-service/payments/api.py` line 26 |
| 2 | `payments.payments.find_payment` | `payments-service/payments/payments.py` | 25 | `payments-service/payments/api.py` line 28 |

## Data

Reads: `payment`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api.get_payment`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api.py` near line 27. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.payments.find_payment`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 25. The payments-team team keeps its unit tests next to the source and reviews every change to it.

