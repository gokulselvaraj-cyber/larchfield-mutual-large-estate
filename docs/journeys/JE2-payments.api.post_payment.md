# Journey JE2-payments.api.post_payment: POST /payments

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 4 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api.post_payment` | `payments-service/payments/api.py` | 21 | `payments-service/payments/api.py` line 20 |
| 2 | `payments.validators.validate_payment` | `payments-service/payments/validators.py` | 10 | `payments-service/payments/api.py` line 22 |
| 3 | `payments.payments.record` | `payments-service/payments/payments.py` | 11 | `payments-service/payments/api.py` line 23 |
| 4 | `payments.invoices.lookup_open` | `payments-service/payments/invoices.py` | 22 | `payments-service/payments/payments.py` line 13 |

## Data

Reads: `invoice`.

Writes: `payment`.

## Hand-overs

- By `data-change` at `payments-service/payments/payments.py` line 14: hands over to JE6-trg_payment_received.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api.post_payment`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api.py` near line 21. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.validators.validate_payment`: check the log of this step first when the journey fails; it sits in `payments-service/payments/validators.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `payments.payments.record`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 11. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `payments.invoices.lookup_open`: check the log of this step first when the journey fails; it sits in `payments-service/payments/invoices.py` near line 22. The payments-team team keeps its unit tests next to the source and reviews every change to it.

