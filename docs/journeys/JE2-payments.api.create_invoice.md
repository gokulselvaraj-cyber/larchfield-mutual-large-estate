# Journey JE2-payments.api.create_invoice: POST /invoices

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api.create_invoice` | `payments-service/payments/api.py` | 11 | `payments-service/payments/api.py` line 10 |
| 2 | `payments.invoices.create_invoice` | `payments-service/payments/invoices.py` | 10 | `payments-service/payments/api.py` line 12 |

## Data

Reads: nothing.

Writes: `invoice`.

## Hand-overs

- By `data-change` at `payments-service/payments/invoices.py` line 12: hands over to JE6-trg_invoice_status.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api.create_invoice`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api.py` near line 11. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.invoices.create_invoice`: check the log of this step first when the journey fails; it sits in `payments-service/payments/invoices.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

