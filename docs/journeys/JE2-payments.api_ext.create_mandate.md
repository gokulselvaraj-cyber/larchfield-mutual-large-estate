# Journey JE2-payments.api_ext.create_mandate: POST /mandates

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_mandate` | `payments-service/payments/api_ext.py` | 24 | `payments-service/payments/api_ext.py` line 23 |
| 2 | `payments.ext_mandate.create` | `payments-service/payments/ext_mandate.py` | 16 | `payments-service/payments/api_ext.py` line 25 |

## Data

Reads: nothing.

Writes: `ext_mandate`.

## Hand-overs

- By `channel` on `ev.mandate.created` at `payments-service/payments/api_ext.py` line 26: hands over to JE3-EvMandateCreatedConsumer.
- By `data-change` at `payments-service/payments/ext_mandate.py` line 18: hands over to JE6-trg_ext_mandate_stamp.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_mandate`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 24. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_mandate.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_mandate.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

