# Journey JE2-payments.api_ext.create_chargeback: POST /chargebacks

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_chargeback` | `payments-service/payments/api_ext.py` | 35 | `payments-service/payments/api_ext.py` line 34 |
| 2 | `payments.ext_chargeback.create` | `payments-service/payments/ext_chargeback.py` | 16 | `payments-service/payments/api_ext.py` line 36 |

## Data

Reads: nothing.

Writes: `ext_chargeback`.

## Hand-overs

- By `channel` on `ev.chargeback.created` at `payments-service/payments/api_ext.py` line 37: hands over to JE3-EvChargebackCreatedConsumer.
- By `data-change` at `payments-service/payments/ext_chargeback.py` line 18: hands over to JE6-trg_ext_chargeback_stamp.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_chargeback`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 35. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_chargeback.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_chargeback.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

