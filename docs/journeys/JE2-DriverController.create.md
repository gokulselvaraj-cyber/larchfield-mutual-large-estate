# Journey JE2-DriverController.create: POST /drivers

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `DriverController.create` | `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` line 29 |
| 2 | `DriverService.create` | `policy-service/src/main/java/com/larchfield/policy/service/DriverService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` line 31 |
| 3 | `DriverRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/DriverRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/DriverService.java` line 26 |

## Data

Reads: nothing.

Writes: `driver`.

## Hand-overs

- By `channel` on `ev.driver.created` at `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` line 32: hands over to JE3-payments.consumers.on_ev_driver_created.

## Known gaps

None.

## Notes for the operator

Step 1, `DriverController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/DriverController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `DriverService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/DriverService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `DriverRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/DriverRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

