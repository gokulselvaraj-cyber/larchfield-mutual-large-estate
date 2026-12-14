# Journey JE2-DriverController.update: PUT /drivers/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `DriverController.update` | `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` | 37 | `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` line 36 |
| 2 | `DriverService.update` | `policy-service/src/main/java/com/larchfield/policy/service/DriverService.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` line 38 |
| 3 | `DriverRepository.update` | `policy-service/src/main/java/com/larchfield/policy/repo/DriverRepository.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/service/DriverService.java` line 31 |

## Data

Reads: nothing.

Writes: `driver`.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `DriverController.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` near line 37. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `DriverService.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/DriverService.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `DriverRepository.update`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/DriverRepository.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

