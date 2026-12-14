# Journey JE6-trg_payment_received: Trigger trg_payment_received after insert on payment

Application: Payments (Python). Owner: payments-team team. Entry kind: JE6.

## What happens

In this journey a row is changed in the table and the database trigger fires. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TRIGGER:trg_payment_received` | `payments-service/sql/ddl.sql` | 23 | `payments-service/sql/ddl.sql` line 23 |
| 2 | `FUNCTION:fn_post_ledger` | `payments-service/sql/ddl.sql` | 17 | `payments-service/sql/ddl.sql` line 23 |

## Data

Reads: nothing.

Writes: `ledger_entry`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `TRIGGER:trg_payment_received`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 23. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `FUNCTION:fn_post_ledger`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 17. The payments-team team keeps its unit tests next to the source and reviews every change to it.

