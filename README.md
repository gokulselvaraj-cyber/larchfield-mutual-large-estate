# Larchfield Mutual: claims, policy and payments

This repository holds the three applications of Larchfield Mutual, a fictional mutual insurer. It is test data: nothing here runs a real business.

| Application | Folder | Language | What it does |
|---|---|---|---|
| A1 Claims | `claims-mainframe/` | COBOL, CICS, JCL | Claim intake screens and the nightly claims batch |
| A2 Policy | `policy-service/` | Java, Spring Boot | Quotes, policies, endorsements, renewals |
| A3 Payments | `payments-service/` | Python, FastAPI | Invoices, payments, refunds, ledger |
| Admin UI | `admin-ui/` | Node | A small admin page |

Contracts: `policy-service/openapi.yaml`, `payments-service/openapi.yaml`, `asyncapi.yaml`. Owners: `CODEOWNERS`, `catalog-info.yaml`. One document per journey sits in `docs/journeys/`.
