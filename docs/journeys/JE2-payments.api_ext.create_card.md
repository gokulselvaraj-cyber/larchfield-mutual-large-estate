# Journey JE2-payments.api_ext.create_card: POST /cards

Application: Payments (Python). Owner: payments-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.api_ext.create_card` | `payments-service/payments/api_ext.py` | 90 | `payments-service/payments/api_ext.py` line 89 |
| 2 | `payments.ext_card.create` | `payments-service/payments/ext_card.py` | 16 | `payments-service/payments/api_ext.py` line 91 |

## Data

Reads: nothing.

Writes: `ext_card`.

## Hand-overs

- By `channel` on `ev.card.created` at `payments-service/payments/api_ext.py` line 92: hands over to JE3-EvCardCreatedConsumer.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.api_ext.create_card`: check the log of this step first when the journey fails; it sits in `payments-service/payments/api_ext.py` near line 90. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.ext_card.create`: check the log of this step first when the journey fails; it sits in `payments-service/payments/ext_card.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

