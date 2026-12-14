# Journey JE2-payments.api_ext.get_currency: GET /currencys/{item_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.get_currency` | `payments-service/payments/api_ext.py` | 63 | `payments-service/payments/api_ext.py` line 62 |
| 2 | `payments.ext_currency.find` | `payments-service/payments/ext_currency.py` | 10 | `payments-service/payments/api_ext.py` line 64 |

## Data

Reads: `ext_currency`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.get_currency`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 63. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_currency.find`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_currency.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

