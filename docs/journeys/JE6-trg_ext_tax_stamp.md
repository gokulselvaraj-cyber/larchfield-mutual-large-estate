# Journey JE6-trg_ext_tax_stamp: Trigger trg_ext_tax_stamp before update on ext_tax

Application: Payments (Python). Owner: payments-team team. Entry kind: JE6.

## What happens

In this journey a row is changed in the table and the database trigger fires. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TRIGGER:trg_ext_tax_stamp` | `payments-service/sql/ddl.sql` | 63 | `payments-service/sql/ddl.sql` line 63 |
| 2 | `FUNCTION:fn_ext_tax_stamp` | `payments-service/sql/ddl.sql` | 57 | `payments-service/sql/ddl.sql` line 63 |

## Data

Reads: nothing.

Writes: `ext_tax`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `TRIGGER:trg_ext_tax_stamp`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 63. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `FUNCTION:fn_ext_tax_stamp`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 57. The payments-team team keeps its unit tests next to the source and reviews every change to it.

