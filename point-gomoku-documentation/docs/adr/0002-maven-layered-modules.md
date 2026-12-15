# ADR 0002 — Layered Maven multi-module structure

Date: 2026-12-15. Status: Accepted.

## Context

The game needs a reusable, testable domain and future web editions. The developer has used multi-module projects but wants guidance creating one.

## Decision

Use a parent/aggregator Maven POM, Maven Wrapper, central compiler/test configuration and separate `game-core`, `game-application`, `game-desktop` modules. Dependencies flow toward the domain. Add only modules currently needed. Use a single repository and modular monolith; do not introduce microservices. Future server and web modules are deferred.

## Consequences

A slightly more complex initial build provides clear dependency boundaries. Core tests run without JavaFX. Future server can reuse domain and application modules. Build module boundaries do not require Java module descriptors (JPMS) at this stage.
