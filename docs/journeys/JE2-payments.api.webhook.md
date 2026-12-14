# Journey JE2-payments.api.webhook: POST /payments/webhook

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 4 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api.webhook` | `payments-service/payments/api.py` | 32 | `payments-service/payments/api.py` line 31 |
| 2 | `payments.validators.verify_signature` | `payments-service/payments/validators.py` | 18 | `payments-service/payments/api.py` line 33 |
| 3 | `payments.payments.record_hook` | `payments-service/payments/payments.py` | 18 | `payments-service/payments/api.py` line 34 |
| 4 | `payments.invoices.lookup_hook` | `payments-service/payments/invoices.py` | 28 | `payments-service/payments/payments.py` line 20 |

## Data

Reads: `invoice`.

Writes: `payment`.

## Hand-overs

- By `channel` on `payment.received` at `payments-service/payments/api.py` line 35: hands over to JE3-PaymentReceivedConsumer.
- By `channel` on `payment.failed` at `payments-service/payments/api.py` line 36: hands over to JE3-PaymentFailedConsumer.
- By `data-change` at `payments-service/payments/payments.py` line 21: hands over to JE6-trg_payment_received.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api.webhook`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api.py` near line 32. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.validators.verify_signature`: check the log of this step first when the journey fails; it sits in `payments-service/payments/validators.py` near line 18. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `payments.payments.record_hook`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 18. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `payments.invoices.lookup_hook`: check the log of this step first when the journey fails; it sits in `payments-service/payments/invoices.py` near line 28. The payments-team team keeps its unit tests next to the source and reviews every change to it.

