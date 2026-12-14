# Journey JE5-CLMEXTR: Job CLMEXTR

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMEXTR` | `claims-mainframe/cobol/CLMEXTR.cbl` | 7 | `claims-mainframe/jcl/CLMEXTR.jcl` line 4 |
| 2 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMEXTR.cbl` line 45 |

## Data

Reads: `CLMMAST`.

Writes: `CLMEXTR.FLAT`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 10: hands over to JE5-CLMAGING.
- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 18: hands over to JE5-CLMPAYRN.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMEXTR`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMEXTR.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

