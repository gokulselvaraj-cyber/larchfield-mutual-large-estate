# Journey JE5-CLMARCHV: Job CLMARCHV

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE5.

## What happens

In this journey the batch job runs its steps in order. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMARCH` | `claims-mainframe/cobol/CLMARCH.cbl` | 7 | `claims-mainframe/jcl/CLMARCHV.jcl` line 4 |
| 2 | `CLMSUBMT` | `claims-mainframe/cobol/CLMSUBMT.cbl` | 7 | `claims-mainframe/jcl/CLMARCHV.jcl` line 7 |

## Data

Reads: `CLMMAST`.

Writes: `CLMARCV`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 38: hands over to JE5-CLMBIG65.
- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 42: hands over to JE5-CLMBIG59.
- By `intrdr` at `claims-mainframe/cobol/CLMSUBMT.cbl` line 32: hands over to JE5-CLMGLPST.

## Known gaps

None.

## Notes for the operator

Step 1, `CLMARCH`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMARCH.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMSUBMT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSUBMT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

