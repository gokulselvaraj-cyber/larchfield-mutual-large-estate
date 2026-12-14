# Journey JE2-QuoteController.get: GET /quotes/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 2 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `QuoteController.get` | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` | 34 | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` line 33 |
| 2 | `QuoteRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/QuoteRepository.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` line 35 |

## Data

Reads: `quote`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `QuoteController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` near line 34. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `QuoteRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/QuoteRepository.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

