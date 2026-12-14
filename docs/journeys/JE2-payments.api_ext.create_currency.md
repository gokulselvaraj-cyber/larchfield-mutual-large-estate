# Journey JE2-payments.api_ext.create_currency: POST /currencys

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_currency` | `payments-service/payments/api_ext.py` | 68 | `payments-service/payments/api_ext.py` line 67 |
| 2 | `payments.ext_currency.create` | `payments-service/payments/ext_currency.py` | 16 | `payments-service/payments/api_ext.py` line 69 |

## Data

Reads: nothing.

Writes: `ext_currency`.

## Hand-overs

- By `channel` on `ev.currency.created` at `payments-service/payments/api_ext.py` line 70: hands over to JE3-EvCurrencyCreatedConsumer.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_currency`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 68. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_currency.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_currency.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

