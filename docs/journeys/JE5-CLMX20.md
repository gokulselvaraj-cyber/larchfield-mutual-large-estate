# Journey JE5-CLMX20: Job CLMX20

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 13 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMPAYCL` | `claims-mainframe/cobol/CLMPAYCL.cbl` | 7 | `claims-mainframe/jcl/CLMX20.jcl` line 4 |
| 2 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 48 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 50 |
| 4 | `CLMGLPST` | `claims-mainframe/cobol/CLMGLPST.cbl` | 7 | `claims-mainframe/jcl/CLMX20.jcl` line 7 |
| 5 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMGLPST.cbl` line 43 |
| 6 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMGLPST.cbl` line 44 |
| 7 | `CLMAGING` | `claims-mainframe/cobol/CLMAGING.cbl` | 7 | `claims-mainframe/jcl/CLMX20.jcl` line 9 |
| 8 | `CLMRATE` | `claims-mainframe/cobol/CLMRATE.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 41 |
| 9 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 42 |
| 10 | `CLMSETTL` | `claims-mainframe/cobol/CLMSETTL.cbl` | 7 | `claims-mainframe/jcl/CLMX20.jcl` line 11 |
| 11 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 51 |
| 12 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 53 |
| 13 | `CLMCHUNK` | `claims-mainframe/cobol/CLMCHUNK.cbl` | 7 | `claims-mainframe/jcl/CLMX20.jcl` line 14 |

## Data

Reads: `PAYREQ`, `CLMMAST`, `CLMEXTR.FLAT`, `CLM_RESERVE_HIST`.

Writes: `PAYOUT`, `AUDITLOG`, `CLM_GL_POSTING`, `PAYREQ`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 128: hands over to JE5-CLMX21.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMPAYCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMGLPST`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMGLPST.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 7, `CLMAGING`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAGING.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 8, `CLMRATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 9, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 10, `CLMSETTL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSETTL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 11, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 12, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 13, `CLMCHUNK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMCHUNK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

