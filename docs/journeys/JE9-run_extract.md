# Journey JE9-run_extract: run_extract.sh

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE9.

## What happens

In this journey an operator runs the shell script by hand. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `SCRIPT:run_extract.sh` | `claims-mainframe/scripts/run_extract.sh` | 4 | `claims-mainframe/scripts/run_extract.sh` line 4 |
| 2 | `CLMEXTR` | `claims-mainframe/cobol/CLMEXTR.cbl` | 7 | `claims-mainframe/jcl/CLMEXTR.jcl` line 4 |
| 3 | `CLMDATE` | `claims-mainframe/cobol/CLMDATE.cbl` | 7 | `claims-mainframe/cobol/CLMEXTR.cbl` line 45 |

## Data

Reads: `CLMMAST`.

Writes: `CLMEXTR.FLAT`.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 10: hands over to JE5-CLMAGING.
- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 18: hands over to JE5-CLMPAYRN.

## Known gaps

None.

## Notes for the operator

Step 1, `SCRIPT:run_extract.sh`: check the log of this step first when the journey fails; it sits in `claims-mainframe/scripts/run_extract.sh` near line 4. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMEXTR`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMEXTR.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMDATE`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMDATE.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

