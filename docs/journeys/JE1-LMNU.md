# Journey JE1-LMNU: LMNU Claims menu

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE1.

## What happens

In this journey a person at a terminal starts the transaction and the screen program answers. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMMENU` | `claims-mainframe/cobol/CLMMENU.cbl` | 7 | `claims-mainframe/csd/LARCHCLM.csd` line 3 |
| 2 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMMENU.cbl` line 37 |

## Data

Reads: nothing.

Writes: `AUDITLOG`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMMENU`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMMENU.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

