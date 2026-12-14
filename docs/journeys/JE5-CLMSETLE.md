# Journey JE5-CLMSETLE: Job CLMSETLE

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMSETTL` | `claims-mainframe/cobol/CLMSETTL.cbl` | 7 | `claims-mainframe/jcl/CLMSETLE.jcl` line 4 |
| 2 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 51 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMSETTL.cbl` line 53 |

## Data

Reads: `CLMMAST`, `PAYREQ`.

Writes: `PAYREQ`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 31: hands over to JE5-CLMARCHV.

## Known gaps

- `program-not-in-read`

## Notes for the operator

Step 1, `CLMSETTL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSETTL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

