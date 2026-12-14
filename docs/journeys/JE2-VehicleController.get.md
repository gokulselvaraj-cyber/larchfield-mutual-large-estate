# Journey JE2-VehicleController.get: GET /vehicles/{id}

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `VehicleController.get` | `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` line 23 |
| 2 | `VehicleService.find` | `policy-service/src/main/java/com/larchfield/policy/service/VehicleService.java` | 20 | `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` line 25 |
| 3 | `VehicleRepository.findById` | `policy-service/src/main/java/com/larchfield/policy/repo/VehicleRepository.java` | 21 | `policy-service/src/main/java/com/larchfield/policy/service/VehicleService.java` line 21 |

## Data

Reads: `vehicle`.

Writes: nothing.

## Hand-overs

None.

## Known gaps

None.

## Notes for the operator

Step 1, `VehicleController.get`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/VehicleController.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `VehicleService.find`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/VehicleService.java` near line 20. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `VehicleRepository.findById`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/VehicleRepository.java` near line 21. The policy-team team keeps its unit tests next to the source and reviews every change to it.

