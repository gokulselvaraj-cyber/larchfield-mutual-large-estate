# Journey JE2-payments.api_ext.create_fee: POST /fees

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_fee` | `payments-service/payments/api_ext.py` | 46 | `payments-service/payments/api_ext.py` line 45 |
| 2 | `payments.ext_fee.create` | `payments-service/payments/ext_fee.py` | 16 | `payments-service/payments/api_ext.py` line 47 |

## Data

Reads: nothing.

Writes: `ext_fee`.

## Hand-overs

- By `channel` on `ev.fee.created` at `payments-service/payments/api_ext.py` line 48: hands over to JE3-EvFeeCreatedConsumer.
- By `data-change` at `payments-service/payments/ext_fee.py` line 18: hands over to JE6-trg_ext_fee_stamp.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_fee`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 46. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_fee.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_fee.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

