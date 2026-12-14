# Journey JE1-LCLS: LCLS Close a claim

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE1.

## What happens

In this journey a person at a terminal starts the transaction and the screen program answers. It has 5 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMCLS` | `claims-mainframe/cobol/CLMCLS.cbl` | 7 | `claims-mainframe/csd/LARCHCLM.csd` line 15 |
| 2 | `VALCLM` | `claims-mainframe/cobol/VALCLM.cbl` | 7 | `claims-mainframe/cobol/CLMCLS.cbl` line 37 |
| 3 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/VALCLM.cbl` line 28 |
| 4 | `CLMLIMIT` | `claims-mainframe/cobol/CLMLIMIT.cbl` | 7 | `claims-mainframe/cobol/VALCLM.cbl` line 29 |
| 5 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMCLS.cbl` line 40 |

## Data

Reads: `CLMMAST`.

Writes: `CLMMAST`, `AUDITLOG`.

## Hand-overs

- By `transaction` at `claims-mainframe/cobol/CLMCLS.cbl` line 41: hands over to JE1-LNTE.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMCLS`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMCLS.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `VALCLM`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/VALCLM.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMLIMIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMLIMIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

