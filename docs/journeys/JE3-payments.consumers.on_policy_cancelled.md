# Journey JE3-payments.consumers.on_policy_cancelled: Consumer of policy.cancelled

Application: Payments (Python). Owner: payments-team team. Entry kind: JE3.

## What happens

In this journey a message arrives on the topic and the consumer handles it. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.consumers.on_policy_cancelled` | `payments-service/payments/consumers.py` | 16 | `payments-service/payments/consumers.py` line 15 |
| 2 | `payments.refunds.issue` | `payments-service/payments/refunds.py` | 11 | `payments-service/payments/consumers.py` line 17 |
| 3 | `payments.payments.find_for_refund` | `payments-service/payments/payments.py` | 31 | `payments-service/payments/refunds.py` line 13 |

## Data

Reads: `payment`.

Writes: `refund`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.consumers.on_policy_cancelled`: check the log of this step first when the journey fails; it sits in `payments-service/payments/consumers.py` near line 16. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.refunds.issue`: check the log of this step first when the journey fails; it sits in `payments-service/payments/refunds.py` near line 11. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `payments.payments.find_for_refund`: check the log of this step first when the journey fails; it sits in `payments-service/payments/payments.py` near line 31. The payments-team team keeps its unit tests next to the source and reviews every change to it.

