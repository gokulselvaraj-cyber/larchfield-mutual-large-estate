# Journey JE4-QuoteExpiryJob.run: @Scheduled 0 30 2 * * *

Application: Policy (Java). Owner: policy-team team. Entry kind: JE4.

## What happens

In this journey the scheduler starts the work at the stated time. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `QuoteExpiryJob.run` | `policy-service/src/main/java/com/larchfield/policy/jobs/QuoteExpiryJob.java` | 18 | `policy-service/src/main/java/com/larchfield/policy/jobs/QuoteExpiryJob.java` line 17 |
| 2 | `QuoteRepository.expireOlderThan` | `policy-service/src/main/java/com/larchfield/policy/repo/QuoteRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/jobs/QuoteExpiryJob.java` line 19 |

## Data

Reads: nothing.

Writes: `quote`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `QuoteExpiryJob.run`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/jobs/QuoteExpiryJob.java` near line 18. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `QuoteRepository.expireOlderThan`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/QuoteRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

