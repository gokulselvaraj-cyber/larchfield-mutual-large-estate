# Journey JE2-payments.api_ext.create_bank: POST /banks

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_bank` | `payments-service/payments/api_ext.py` | 79 | `payments-service/payments/api_ext.py` line 78 |
| 2 | `payments.ext_bank.create` | `payments-service/payments/ext_bank.py` | 16 | `payments-service/payments/api_ext.py` line 80 |

## Data

Reads: nothing.

Writes: `ext_bank`.

## Hand-overs

- By `channel` on `ev.bank.created` at `payments-service/payments/api_ext.py` line 81: hands over to JE3-EvBankCreatedConsumer.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_bank`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 79. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_bank.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_bank.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

