# Journey JE2-payments.api_ext.get_bank: GET /banks/{item_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.get_bank` | `payments-service/payments/api_ext.py` | 74 | `payments-service/payments/api_ext.py` line 73 |
| 2 | `payments.ext_bank.find` | `payments-service/payments/ext_bank.py` | 10 | `payments-service/payments/api_ext.py` line 75 |

## Data

Reads: `ext_bank`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.get_bank`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 74. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_bank.find`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_bank.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

