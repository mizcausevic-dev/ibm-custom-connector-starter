# Changelog

All notable changes to `ibm-custom-connector-starter` are documented in this file.

## [1.0.0] - 2026-05-15

### Added

- Public starter repo with IBM App Connect-inspired overview, connector anatomy, descriptor, packaging, verification, and docs surfaces
- Copyable starter assets for descriptor JSON, Java factory code, operation handler, service registration, and assembly descriptor
- Spring Boot JSON APIs for summary, connector metadata, operations, descriptor fields, packaging steps, review checks, and starter assets
- Real browser-rendered README proof captures with route-specific composition

### Framing

- Positioned the repo as a reviewable starter for integration engineers instead of a thin archive wrapper
- Kept packaging guidance explicit so teams can inspect descriptor and service loader behavior before shipping a connector bundle

## [0.1.0] - 2026-03-07

### Prototype

- Sketched the minimum starter shape: descriptor, connector factory, one operation class, and assembly descriptor
- Focused on the gap between sample code and repeatable packaging handoff

## [0.0.5] - 2025-10-18

### Design

- Broke the starter into review lanes: operation contracts, descriptor fields, runtime registration, and packaging checks
- Chose a starter-template framing so new integrators could extend the repo without reverse-engineering App Connect packaging conventions

## [0.0.3] - 2024-09-12

### Research

- Cataloged the recurring problems in enterprise integration teams: hidden credential fields, brittle service registration, and connector bundles that only one engineer could reproduce
- Compared internal starter patterns against the kinds of legibility expectations platform teams now bring to CI and artifact review

## [0.0.1] - 2023-06-21

### Idea origin

- Recognized that connector SDK examples solved “can it compile” more often than “can another team safely inherit this”
- Started treating connector packaging as an operator-readability problem, not just a Java build problem

## [0.0.0] - 2022-11-03

### Background signal

- Early integration governance work made it clear that opaque adapter bundles create the same ownership and audit gaps that later showed up in AI toolchains and protocol work
