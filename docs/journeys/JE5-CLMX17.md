# Journey JE5-CLMX17: Job CLMX17

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 5 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMEXTR` | `claims-mainframe/cobol/CLMEXTR.cbl` | 7 | `claims-mainframe/jcl/CLMX17.jcl` line 4 |
| 2 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMEXTR.cbl` line 45 |
| 3 | `CLMPAYCL` | `claims-mainframe/cobol/CLMPAYCL.cbl` | 7 | `claims-mainframe/jcl/CLMX17.jcl` line 7 |
| 4 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 48 |
| 5 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 50 |

## Data

Reads: `CLMMAST`, `PAYREQ`.

Writes: `CLMEXTR.FLAT`, `PAYOUT`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 116: hands over to JE5-CLMX18.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMEXTR`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMEXTR.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMPAYCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

