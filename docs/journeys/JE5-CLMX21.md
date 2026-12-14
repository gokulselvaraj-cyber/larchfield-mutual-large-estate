# Journey JE5-CLMX21: Job CLMX21

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 4 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMSETTL` | `claims-mainframe/cobol/CLMSETTL.cbl` | 7 | `claims-mainframe/jcl/CLMX21.jcl` line 4 |
| 2 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 51 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 53 |
| 4 | `CLMCHUNK` | `claims-mainframe/cobol/CLMCHUNK.cbl` | 7 | `claims-mainframe/jcl/CLMX21.jcl` line 7 |

## Data

Reads: `CLMMAST`, `PAYREQ`.

Writes: `PAYREQ`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 132: hands over to JE5-CLMX22.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMSETTL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSETTL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMCHUNK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMCHUNK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

