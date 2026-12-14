# Journey JE5-CLMPAYRN: Job CLMPAYRN

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMPAYCL` | `claims-mainframe/cobol/CLMPAYCL.cbl` | 7 | `claims-mainframe/jcl/CLMPAYRN.jcl` line 4 |
| 2 | `CLMPAYCK` | `claims-mainframe/cobol/CLMPAYCK.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 48 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMPAYCL.cbl` line 50 |

## Data

Reads: `PAYREQ`.

Writes: `PAYOUT`, `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 22: hands over to JE5-CLMPURGE.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMPAYCL`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCL.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMPAYCK`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPAYCK.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

