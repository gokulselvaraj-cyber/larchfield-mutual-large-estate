# Journey JE5-CLMX24: Job CLMX24

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 9 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMCHUNK` | `claims-mainframe/cobol/CLMCHUNK.cbl` | 7 | `claims-mainframe/jcl/CLMX24.jcl` line 4 |
| 2 | `CLMRSRPT` | `claims-mainframe/cobol/CLMRSRPT.cbl` | 7 | `claims-mainframe/jcl/CLMX24.jcl` line 6 |
| 3 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMRSRPT.cbl` line 35 |
| 4 | `CLMARCH` | `claims-mainframe/cobol/CLMARCH.cbl` | 7 | `claims-mainframe/jcl/CLMX24.jcl` line 8 |
| 5 | `CLMEXTR` | `claims-mainframe/cobol/CLMEXTR.cbl` | 7 | `claims-mainframe/jcl/CLMX24.jcl` line 11 |
| 6 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMEXTR.cbl` line 45 |
| 7 | `CLMPAYCL` | `claims-mainframe/cobol/CLMPAYCL.cbl` | 7 | `claims-mainframe/jcl/CLMX24.jcl` line 14 |
| 8 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 48 |
| 9 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 50 |

## Data

Reads: `CLMMAST`, `CLM_RESERVE_HIST`, `PAYREQ`.

Writes: `RSVRPT`, `CLMARCV`, `CLMEXTR.FLAT`, `PAYOUT`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 144: hands over to JE5-CLMX25.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMCHUNK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMCHUNK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMRSRPT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRSRPT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMARCH`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMARCH.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMEXTR`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMEXTR.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 7, `CLMPAYCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 8, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 9, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

