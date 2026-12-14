# Journey JE2-payments.api_ext.create_remittance: POST /remittances

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_remittance` | `payments-service/payments/api_ext.py` | 101 | `payments-service/payments/api_ext.py` line 100 |
| 2 | `payments.ext_remittance.create` | `payments-service/payments/ext_remittance.py` | 16 | `payments-service/payments/api_ext.py` line 102 |

## Data

Reads: nothing.

Writes: `ext_remittance`.

## Hand-overs

- By `channel` on `ev.remittance.created` at `payments-service/payments/api_ext.py` line 103: hands over to JE3-EvRemittanceCreatedConsumer.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_remittance`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 101. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_remittance.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_remittance.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

