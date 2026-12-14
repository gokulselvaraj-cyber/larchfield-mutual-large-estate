# Journey JE4-CTM-CLMX02: Control-M CLMX02 01:00 on weekdays

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 1 step; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CTM:CLMX02` | `claims-mainframe/controlm/LARCH-NIGHTLY.xml` | 51 | `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 51 |

## Data

Reads: nothing.

Writes: nothing.

## Hand-overs

- By `job-successor` at `claims-mainframe/controlm/LARCH-NIGHTLY.xml` line 52: hands over to JE5-CLMX02.

## Known gaps

None.

## Notes for the operator

Step 1, `CTM:CLMX02`: check the log of this step first when the journey fails; it sits in `claims-mainframe/controlm/LARCH-NIGHTLY.xml` near line 51. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

