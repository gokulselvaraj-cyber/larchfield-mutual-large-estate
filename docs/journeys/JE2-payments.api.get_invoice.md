# Journey JE2-payments.api.get_invoice: GET /invoices/{invoice_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api.get_invoice` | `payments-service/payments/api.py` | 16 | `payments-service/payments/api.py` line 15 |
| 2 | `payments.invoices.find_invoice` | `payments-service/payments/invoices.py` | 16 | `payments-service/payments/api.py` line 17 |

## Data

Reads: `invoice`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api.get_invoice`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.invoices.find_invoice`: check the log of this step first when the journey fails; it sits in `payments-service/payments/invoices.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

