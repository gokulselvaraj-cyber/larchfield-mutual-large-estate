# Journey JE3-payments.consumers.on_ev_beneficiary_created: Consumer of ev.beneficiary.created

Application: Payments (Python). Owner: payments-team team. Entry kind: JE3.

## What happens

In this journey a message arrives on the topic and the consumer handles it. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `payments.consumers.on_ev_beneficiary_created` | `payments-service/payments/consumers.py` | 21 | `payments-service/payments/consumers.py` line 20 |
| 2 | `payments.audit.record` | `payments-service/payments/audit.py` | 10 | `payments-service/payments/consumers.py` line 22 |

## Data

Reads: nothing.

Writes: `audit_log`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `payments.consumers.on_ev_beneficiary_created`: check the log of this step first when the journey fails; it sits in `payments-service/payments/consumers.py` near line 21. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `payments.audit.record`: check the log of this step first when the journey fails; it sits in `payments-service/payments/audit.py` near line 10. The payments-team team keeps its unit tests next to the source and reviews every change to it.

