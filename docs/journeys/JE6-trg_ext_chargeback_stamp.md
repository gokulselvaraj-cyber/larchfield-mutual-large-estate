# Journey JE6-trg_ext_chargeback_stamp: Trigger trg_ext_chargeback_stamp before update on ext_chargeback

Application: Payments (Python). Owner: payments-team team. Entry kind: JE6.

## What happens

In this journey a row is changed in the table and the database trigger fires. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `TRIGGER:trg_ext_chargeback_stamp` | `payments-service/sql/ddl.sql` | 47 | `payments-service/sql/ddl.sql` line 47 |
| 2 | `FUNCTION:fn_ext_chargeback_stamp` | `payments-service/sql/ddl.sql` | 41 | `payments-service/sql/ddl.sql` line 47 |

## Data

Reads: nothing.

Writes: `ext_chargeback`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `TRIGGER:trg_ext_chargeback_stamp`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 47. The payments-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `FUNCTION:fn_ext_chargeback_stamp`: check the log of this step first when the journey fails; it sits in `payments-service/sql/ddl.sql` near line 41. The payments-team team keeps its unit tests next to the source and reviews every change to it.

