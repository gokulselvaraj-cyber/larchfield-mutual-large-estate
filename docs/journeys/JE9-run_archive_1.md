# Journey JE9-run_archive_1: run_archive_1.sh

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE9.

## What happens

In this journey an operator runs the shell script by hand. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `SCRIPT:run_archive_1.sh` | `claims-mainframe/scripts/run_archive_1.sh` | 4 | `claims-mainframe/scripts/run_archive_1.sh` line 4 |
| 2 | `CLMARCH` | `claims-mainframe/cobol/CLMARCH.cbl` | 7 | `claims-mainframe/jcl/CLMARCHV.jcl` line 4 |
| 3 | `CLMSUBMT` | `claims-mainframe/cobol/CLMSUBMT.cbl` | 7 | `claims-mainframe/jcl/CLMARCHV.jcl` line 7 |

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

Step 1, `SCRIPT:run_archive_1.sh`: check the log of this step first when the journey fails; it sits in `claims-mainframe/scripts/run_archive_1.sh` near line 4. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 2, `CLMARCH`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMARCH.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

Step 3, `CLMSUBMT`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMSUBMT.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

