# Journey JE2-VehicleController.create: POST /vehicles

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `VehicleController.create` | `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` | 30 | `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` line 29 |
| 2 | `VehicleService.create` | `policy-service/src/main/java/com/larchfield/policy/service/VehicleService.java` | 25 | `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` line 31 |
| 3 | `VehicleRepository.insert` | `policy-service/src/main/java/com/larchfield/policy/repo/VehicleRepository.java` | 26 | `policy-service/src/main/java/com/larchfield/policy/service/VehicleService.java` line 26 |

## Data

Reads: nothing.

Writes: `vehicle`.

## Hand-overs

- By `channel` on `ev.vehicle.created` at `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` line 32: hands over to JE3-payments.consumers.on_ev_vehicle_created.

## Known gaps

None.

## Notes for the operator

Step 1, `VehicleController.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` near line 30. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `VehicleService.create`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/VehicleService.java` near line 25. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `VehicleRepository.insert`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/VehicleRepository.java` near line 26. The policy-team team keeps its unit tests next to the source and reviews every change to it.

