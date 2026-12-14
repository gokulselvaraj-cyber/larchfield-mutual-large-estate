# Architecture

A1 Claims runs on the mainframe: CICS screens write the claims file; the nightly Control-M chain reads it. A2 Policy and A3 Payments run on Kubernetes and talk through Kafka topics listed in `asyncapi.yaml`. A2 also calls a claims gateway over HTTP; that call is not bound to a route in this repository.

