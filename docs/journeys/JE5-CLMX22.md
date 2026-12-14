# Journey JE5-CLMX22: Job CLMX22

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 6 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMARCH` | `claims-mainframe/cobol/CLMARCH.cbl` | 7 | `claims-mainframe/jcl/CLMX22.jcl` line 4 |
| 2 | `CLMEXTR` | `claims-mainframe/cobol/CLMEXTR.cbl` | 7 | `claims-mainframe/jcl/CLMX22.jcl` line 7 |
| 3 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMEXTR.cbl` line 45 |
| 4 | `CLMPAYCL` | `claims-mainframe/cobol/CLMPAYCL.cbl` | 7 | `claims-mainframe/jcl/CLMX22.jcl` line 10 |
| 5 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 48 |
| 6 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 50 |

## Data

Reads: `CLMMAST`, `PAYREQ`.

Writes: `CLMARCV`, `CLMEXTR.FLAT`, `PAYOUT`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 136: hands over to JE5-CLMX23.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMARCH`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMARCH.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMEXTR`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMEXTR.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMPAYCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

