# Journey JE2-payments.api_ext.create_tax: POST /taxs

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_tax` | `payments-service/payments/api_ext.py` | 57 | `payments-service/payments/api_ext.py` line 56 |
| 2 | `payments.ext_tax.create` | `payments-service/payments/ext_tax.py` | 16 | `payments-service/payments/api_ext.py` line 58 |

## Data

Reads: nothing.

Writes: `ext_tax`.

## Hand-overs

- By `channel` on `ev.tax.created` at `payments-service/payments/api_ext.py` line 59: hands over to JE3-EvTaxCreatedConsumer.
- By `data-change` at `payments-service/payments/ext_tax.py` line 18: hands over to JE6-trg_ext_tax_stamp.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_tax`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 57. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_tax.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_tax.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

