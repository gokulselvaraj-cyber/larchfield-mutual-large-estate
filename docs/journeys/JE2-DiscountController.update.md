# Journey JE2-DiscountController.update: PUT /discounts/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `DiscountController.update` | `policy-service/src/main/java/com/larchfield/policy/web/DiscountController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/DiscountController.java` line 36 |
| 2 | `DiscountService.update` | `policy-service/src/main/java/com/larchfield/policy/service/DiscountService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/DiscountController.java` line 38 |
| 3 | `DiscountRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/DiscountRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/DiscountService.java` line 31 |

## Data

Reads: nothing.

Writes: `discount`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `DiscountController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/DiscountController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `DiscountService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/DiscountService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `DiscountRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/DiscountRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

