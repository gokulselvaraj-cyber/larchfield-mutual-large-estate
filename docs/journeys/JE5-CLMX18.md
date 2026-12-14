# Journey JE5-CLMX18: Job CLMX18

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 7 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMAGING` | `claims-mainframe/cobol/CLMAGING.cbl` | 7 | `claims-mainframe/jcl/CLMX18.jcl` line 4 |
| 2 | `CLMRATE` | `claims-mainframe/cobol/CLMRATE.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 41 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 42 |
| 4 | `CLMSETTL` | `claims-mainframe/cobol/CLMSETTL.cbl` | 7 | `claims-mainframe/jcl/CLMX18.jcl` line 6 |
| 5 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 51 |
| 6 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 53 |
| 7 | `CLMCHUNK` | `claims-mainframe/cobol/CLMCHUNK.cbl` | 7 | `claims-mainframe/jcl/CLMX18.jcl` line 9 |

## Data

Reads: `CLMEXTR.FLAT`, `CLM_RESERVE_HIST`, `CLMMAST`, `PAYREQ`.

Writes: `AUDITLOG`, `PAYREQ`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 120: hands over to JE5-CLMX19.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMAGING`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAGING.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMRATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMSETTL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSETTL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 7, `CLMCHUNK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMCHUNK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

