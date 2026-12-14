# Journey JE5-CLMAGING: Job CLMAGING

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMAGING` | `claims-mainframe/cobol/CLMAGING.cbl` | 7 | `claims-mainframe/jcl/CLMAGING.jcl` line 4 |
| 2 | `CLMRATE` | `claims-mainframe/cobol/CLMRATE.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 41 |
| 3 | `CLMAUDIT` | `claims-mainframe/cobol/CLMAUDIT.cbl` | 7 | `claims-mainframe/cobol/CLMAGING.cbl` line 42 |

## Data

Reads: `CLMEXTR.FLAT`, `CLM_RESERVE_HIST`.

Writes: `AUDITLOG`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 14: hands over to JE5-CLMRSRPT.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMAGING`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAGING.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMRATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMRATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMAUDIT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMAUDIT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

