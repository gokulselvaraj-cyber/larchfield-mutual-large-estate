# Journey JE5-CLMGLPST: Job CLMGLPST

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMGLPST` | `claims-mainframe/cobol/CLMGLPST.cbl` | 7 | `claims-mainframe/jcl/CLMGLPST.jcl` line 4 |
| 2 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMGLPST.cbl` line 43 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMGLPST.cbl` line 44 |

## Data

Reads: `CLMMAST`.

Writes: `CLM_GL_POSTING`, `AUDITLOG`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMGLPST`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMGLPST.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

