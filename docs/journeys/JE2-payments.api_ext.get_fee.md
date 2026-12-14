# Journey JE2-payments.api_ext.get_fee: GET /fees/{item_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.get_fee` | `payments-service/payments/api_ext.py` | 41 | `payments-service/payments/api_ext.py` line 40 |
| 2 | `payments.ext_fee.find` | `payments-service/payments/ext_fee.py` | 10 | `payments-service/payments/api_ext.py` line 42 |

## Data

Reads: `ext_fee`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.get_fee`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 41. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_fee.find`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_fee.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

