# Journey JE5-CLMX15: Job CLMX15

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 10 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMGLPST` | `claims-mainframe/cobol/CLMGLPST.cbl` | 7 | `claims-mainframe/jcl/CLMX15.jcl` line 4 |
| 2 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMGLPST.cbl` line 43 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMGLPST.cbl` line 44 |
| 4 | `CLMAGING` | `claims-mainframe/cobol/CLMAGING.cbl` | 7 | `claims-mainframe/jcl/CLMX15.jcl` line 6 |
| 5 | `CLMRATE` | `claims-mainframe/cobol/CLMRATE.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 41 |
| 6 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 42 |
| 7 | `CLMSETTL` | `claims-mainframe/cobol/CLMSETTL.cbl` | 7 | `claims-mainframe/jcl/CLMX15.jcl` line 8 |
| 8 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 51 |
| 9 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 53 |
| 10 | `CLMCHUNK` | `claims-mainframe/cobol/CLMCHUNK.cbl` | 7 | `claims-mainframe/jcl/CLMX15.jcl` line 11 |

## Data

Reads: `CLMMAST`, `CLMEXTR.FLAT`, `CLM_RESERVE_HIST`, `PAYREQ`.

Writes: `CLM_GL_POSTING`, `AUDITLOG`, `PAYREQ`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 108: hands over to JE5-CLMX16.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMGLPST`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMGLPST.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMAGING`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAGING.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMRATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 7, `CLMSETTL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSETTL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 8, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 9, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 10, `CLMCHUNK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMCHUNK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

