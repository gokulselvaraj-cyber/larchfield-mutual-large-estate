# Journey JE12-CLMORPH2: Program CLMORPH2, nothing starts it

Application: Claims (mainframe). Owner: claims-platform team. Entry kind: JE12.

## What happens

In this journey nothing in the estate starts this program; it is kept for old fix-ups. It has 1 step; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `CLMORPH2` | `claims-mainframe/cobol/CLMORPH2.cbl` | 7 | `claims-mainframe/cobol/CLMORPH2.cbl` line 7 |

## Data

Reads: `CLM_POLICY_COVER`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

- `no-starter-in-read`

## Notes for the operator

Step 1, `CLMORPH2`: check the log of this step first when the journey fails; it sits in `claims-mainframe/cobol/CLMORPH2.cbl` near line 7. The claims-platform team keeps its unit tests next to the source and reviews every change to it.

