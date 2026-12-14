# Journey JE2-payments.api_ext.get_tax: GET /taxs/{item_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.get_tax` | `payments-service/payments/api_ext.py` | 52 | `payments-service/payments/api_ext.py` line 51 |
| 2 | `payments.ext_tax.find` | `payments-service/payments/ext_tax.py` | 10 | `payments-service/payments/api_ext.py` line 53 |

## Data

Reads: `ext_tax`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.get_tax`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 52. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_tax.find`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_tax.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

