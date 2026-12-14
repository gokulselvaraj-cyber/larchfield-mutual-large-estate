# Journey JE2-payments.api.create_refund: POST /refunds

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api.create_refund` | `payments-service/payments/api.py` | 40 | `payments-service/payments/api.py` line 39 |
| 2 | `payments.refunds.issue` | `payments-service/payments/refunds.py` | 11 | `payments-service/payments/api.py` line 41 |
| 3 | `payments.payments.find_for_refund` | `payments-service/payments/payments.py` | 31 | `payments-service/payments/refunds.py` line 13 |

## Data

Reads: `payment`.

Writes: `refund`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api.create_refund`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api.py` near line 40. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.refunds.issue`: check the log of this step first when the journey fails; it sits in `payments-service/payments/refunds.py` near line 11. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `payments.payments.find_for_refund`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 31. The payments-team team keeps its unit tests next to the source and reviews every change to it.

