# Journey JE5-CLMPURGE: Job CLMPURGE

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 1 step; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMPURGE` | `claims-mainframe/cobol/CLMPURGE.cbl` | 7 | `claims-mainframe/jcl/CLMPURGE.jcl` line 4 |

## Data

Reads: `CLMMAST`.

Writes: `CLMMAST`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 30: hands over to JE5-CLMARCHV.

## Known gaps

- `job-name-shared`

## Notes for the operator

Step 1, `CLMPURGE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMPURGE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

