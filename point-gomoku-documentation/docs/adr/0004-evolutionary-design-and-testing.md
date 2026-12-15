# ADR 0004 — Evolutionary design and targeted testing

Date: 2026-12-15. Status: Accepted.

## Context

The primary project goal is developer growth, without excessive upfront planning or documentation. JUnit is familiar; TDD is new.

## Decision

Use just-in-time design, small feature slices and selective TDD for essential game rules and edge cases. Use manual GUI tests initially. Keep essential Markdown documentation, lightweight UML, ADRs, Git feature branches and Conventional Commits. Add CI for build/tests when useful; do not mandate coverage percentages or rigid process metrics.

## Consequences

Design evolves through review and refactoring; avoid speculative interfaces and framework complexity. The developer implements most core code, with AI providing guidance and substantial GUI help as agreed. See COLLABORATION.md for the practical workflow.
