# Journey JE1-LPAY: LPAY Approve a payment

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE1.

## What happens

In this journey a person at a terminal starts the transaction and the screen program answers. It has 6 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMPAY` | `claims-mainframe/cobol/CLMPAY.cbl` | 7 | `claims-mainframe/csd/LARCHCLM.csd` line 13 |
| 2 | `VALCLM` | `claims-mainframe/cobol/VALCLM.cbl` | 7 | `claims-mainframe/cobol/CLMPAY.cbl` line 37 |
| 3 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/VALCLM.cbl` line 28 |
| 4 | `CLMLIMIT` | `claims-mainframe/cobol/CLMLIMIT.cbl` | 7 | `claims-mainframe/cobol/VALCLM.cbl` line 29 |
| 5 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAY.cbl` line 39 |
| 6 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAY.cbl` line 41 |

## Data

Reads: `CLMMAST`, `PAYREQ`.

Writes: `PAYREQ`, `AUDITLOG`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMPAY`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAY.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `VALCLM`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/VALCLM.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMLIMIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMLIMIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

