# Architecture

## Overview

`ibm-custom-connector-starter` is a Spring Boot reference app plus starter-template payloads for IBM App Connect custom connector work. The repo is designed to answer two questions quickly:

1. What does a credible connector starter need to include?
2. Can another integration engineer inspect and extend it without reverse-engineering packaging details?

## Runtime shape

- `IbmCustomConnectorStarterApplication`
  - Boots the Spring app and serves both HTML and JSON surfaces.
- `StarterService`
  - Aggregates sample connector metadata, descriptor fields, packaging steps, review checks, and starter assets into one consistent snapshot.
- `StarterApiController`
  - Exposes machine-readable JSON routes for tests, automation, and downstream tooling.
- `PageController`
  - Renders IBM-inspired HTML surfaces for overview, connector anatomy, descriptor review, packaging flow, verification, and docs.

## Starter-template payloads

The `starter/connector-template` directory holds the reusable seed files:

- descriptor JSON
- assembly descriptor
- Java connector factory
- Java operation handler
- service registration file

These files are intentionally small and explicit so they work as a baseline, not as opaque magic.

## Review model

The repo organizes connector work across four lanes:

- operation modeling
- descriptor fields
- runtime registration
- packaging and verification

That structure makes the starter useful to:

- integration engineers extending the connector
- platform teams reviewing secret and packaging posture
- technical leads evaluating whether the starter is safe to standardize

## Proof strategy

README assets are captured from the real running app with route-specific viewport sizes. This avoids the dead space and overflow issues that show up when static mock assets are generated without browser layout behavior.
