# Journey JE2-DocumentController.store: POST /policies/{id}/documents

Application: Policy (Java). Owner: policy-team team. Entry kind: JE2.

## What happens

In this journey a client calls the HTTP route and the handler runs. It has 3 steps; the order below is the order the code calls them.

## Steps

| Step | Unit | File | Line | Called from |
|---|---|---|---|---|
| 1 | `DocumentController.store` | `policy-service/src/main/java/com/larchfield/policy/web/DocumentController.java` | 24 | `policy-service/src/main/java/com/larchfield/policy/web/DocumentController.java` line 23 |
| 2 | `DocumentService.store` | `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` | 28 | `policy-service/src/main/java/com/larchfield/policy/web/DocumentController.java` line 25 |
| 3 | `DocumentRepository.insertStored` | `policy-service/src/main/java/com/larchfield/policy/repo/DocumentRepository.java` | 29 | `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` line 29 |

## Data

Reads: nothing.

Writes: `policy_document`.

## Hand-overs

- By `channel` on `policy.document.stored` at `policy-service/src/main/java/com/larchfield/policy/web/DocumentController.java` line 26: nothing in the estate receives it.

## Known gaps

- `no-reader-in-read`

## Notes for the operator

Step 1, `DocumentController.store`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/web/DocumentController.java` near line 24. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 2, `DocumentService.store`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/service/DocumentService.java` near line 28. The policy-team team keeps its unit tests next to the source and reviews every change to it.

Step 3, `DocumentRepository.insertStored`: check the log of this step first when the journey fails; it sits in `policy-service/src/main/java/com/larchfield/policy/repo/DocumentRepository.java` near line 29. The policy-team team keeps its unit tests next to the source and reviews every change to it.

