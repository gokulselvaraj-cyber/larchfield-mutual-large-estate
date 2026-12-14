# Journey JE9-rebuild-index: rebuild-index.sh

Application: Policy (Java). Owner: policy-team team. Entry kind: JE9.

## What happens

In this journey an operator runs the shell script by hand. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `SCRIPT:rebuild-index.sh` | `policy-service/scripts/rebuild-index.sh` | 3 | `policy-service/scripts/rebuild-index.sh` line 3 |
| 2 | `PolicyIndexRebuilder.main` | `policy-service/src/main/java/com/larchfield/policy/tools/PolicyIndexRebuilder.java` | 4 | `policy-service/scripts/rebuild-index.sh` line 4 |

## Data

Reads: nothing.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `SCRIPT:rebuild-index.sh`: check the log of this step first when the journey fails; it sits in `policy-service/scripts/rebuild-index.sh` near line 3. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyIndexRebuilder.main`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/tools/PolicyIndexRebuilder.java` near line 4. The policy-team team keeps its unit tests next to the source and reviews every change to it.

