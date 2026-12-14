# Journey JE2-payments.api_ext.get_mandate: GET /mandates/{item_id}

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.get_mandate` | `payments-service/payments/api_ext.py` | 19 | `payments-service/payments/api_ext.py` line 18 |
| 2 | `payments.ext_mandate.find` | `payments-service/payments/ext_mandate.py` | 10 | `payments-service/payments/api_ext.py` line 20 |

## Data

Reads: `ext_mandate`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.get_mandate`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 19. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_mandate.find`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_mandate.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

