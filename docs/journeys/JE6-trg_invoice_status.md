# Journey JE6-trg_invoice_status: Trigger trg_invoice_status before update on invoice

Application: Payments (Python). Owner: payments-team team. Entry kind: JE6.

## What happens

In this journey a row is changed in the table and the database trigger fires. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TRIGGER:trg_invoice_status` | `payments-service/sql/ddl.sql` | 31 | `payments-service/sql/ddl.sql` line 31 |
| 2 | `FUNCTION:fn_check_invoice_status` | `payments-service/sql/ddl.sql` | 25 | `payments-service/sql/ddl.sql` line 31 |

## Data

Reads: nothing.

Writes: `invoice`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `TRIGGER:trg_invoice_status`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 31. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `FUNCTION:fn_check_invoice_status`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 25. The payments-team team keeps its unit tests next to the source and reviews every change to it.

