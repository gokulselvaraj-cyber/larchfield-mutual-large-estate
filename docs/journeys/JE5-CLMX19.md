# Journey JE5-CLMX19: Job CLMX19

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 8 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMRSRPT` | `claims-mainframe/cobol/CLMRSRPT.cbl` | 7 | `claims-mainframe/jcl/CLMX19.jcl` line 4 |
| 2 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMRSRPT.cbl` line 35 |
| 3 | `CLMARCH` | `claims-mainframe/cobol/CLMARCH.cbl` | 7 | `claims-mainframe/jcl/CLMX19.jcl` line 6 |
| 4 | `CLMEXTR` | `claims-mainframe/cobol/CLMEXTR.cbl` | 7 | `claims-mainframe/jcl/CLMX19.jcl` line 9 |
| 5 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMEXTR.cbl` line 45 |
| 6 | `CLMPAYCL` | `claims-mainframe/cobol/CLMPAYCL.cbl` | 7 | `claims-mainframe/jcl/CLMX19.jcl` line 12 |
| 7 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 48 |
| 8 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 50 |

## Data

Reads: `CLM_RESERVE_HIST`, `CLMMAST`, `PAYREQ`.

Writes: `RSVRPT`, `CLMARCV`, `CLMEXTR.FLAT`, `PAYOUT`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 124: hands over to JE5-CLMX20.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMRSRPT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRSRPT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMARCH`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMARCH.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMEXTR`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMEXTR.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMPAYCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 7, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 8, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

