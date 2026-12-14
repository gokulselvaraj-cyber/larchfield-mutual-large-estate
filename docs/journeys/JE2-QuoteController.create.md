# Journey JE2-QuoteController.create: POST /quotes

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 5 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `QuoteController.create` | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` line 25 |
| 2 | `PolicyValidator.validateQuote` | `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` | 35 | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` line 27 |
| 3 | `RateService.priceQuote` | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` line 28 |
| 4 | `RateRepository.lookupQuote` | `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` line 26 |
| 5 | `QuoteRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/QuoteRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` line 29 |

## Data

Reads: `rate_table`.

Writes: `quote`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `QuoteController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/QuoteController.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `PolicyValidator.validateQuote`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/rules/PolicyValidator.java` near line 35. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `RateService.priceQuote`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/RateService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 4, `RateRepository.lookupQuote`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/RateRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 5, `QuoteRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/QuoteRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

