# Journey JE1-LFNL: LFNL File a new claim

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE1.

## What happens

In this journey a person at a terminal starts the transaction and the screen program answers. It has 12 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMFNOL` | `claims-mainframe/cobol/CLMFNOL.cbl` | 7 | `claims-mainframe/csd/LARCHCLM.csd` line 5 |
| 2 | `VALCLM` | `claims-mainframe/cobol/VALCLM.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 37 |
| 3 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/VALCLM.cbl` line 28 |
| 4 | `CLMLIMIT` | `claims-mainframe/cobol/CLMLIMIT.cbl` | 7 | `claims-mainframe/cobol/VALCLM.cbl` line 29 |
| 5 | `CLMPOLCK` | `claims-mainframe/cobol/CLMPOLCK.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 38 |
| 6 | `CLMDUPCK` | `claims-mainframe/cobol/CLMDUPCK.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 39 |
| 7 | `CLMNUMGN` | `claims-mainframe/cobol/CLMNUMGN.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 40 |
| 8 | `CLMFRAUD` | `claims-mainframe/cobol/CLMFRAUD.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 41 |
| 9 | `CLMRATE` | `claims-mainframe/cobol/CLMRATE.cbl` | 7 | `claims-mainframe/cobol/CLMFRAUD.cbl` line 30 |
| 10 | `CLMRSVCL` | `claims-mainframe/cobol/CLMRSVCL.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 42 |
| 11 | `CLMRATE` | `claims-mainframe/cobol/CLMRATE.cbl` | 7 | `claims-mainframe/cobol/CLMRSVCL.cbl` line 28 |
| 12 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMFNOL.cbl` line 44 |

## Data

Reads: `CLM_POLICY_COVER`, `CLMMAST`, `FRAUDLST`.

Writes: `CLMMAST`, `CLM_RESERVE_HIST`, `AUDITLOG`.

## Hand-overs

- By `cics-xctl` at `claims-mainframe/cobol/CLMFNOL.cbl` line 45: hands over to JE1-LINQ.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMFNOL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMFNOL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `VALCLM`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/VALCLM.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 4, `CLMLIMIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMLIMIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 5, `CLMPOLCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPOLCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 6, `CLMDUPCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDUPCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 7, `CLMNUMGN`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMNUMGN.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 8, `CLMFRAUD`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMFRAUD.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 9, `CLMRATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 10, `CLMRSVCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRSVCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 11, `CLMRATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 12, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

