# ADR 0003 — Shared rules and private state

Date: 2026-12-15. Status: Accepted direction; detailed API TBD.

## Context

Classic should reproduce the show and Custom should vary agreed settings. Secret bidding is central, and future multiplayer must not send hidden data to opponents.

## Decision

Use one domain engine with immutable match configuration. Classic has fixed settings after rule verification; Custom validates editable parameters. Separate complete internal state from player-specific read views. Hotseat uses a neutral handoff and trusts players; future server is authoritative and sends only permitted data.

## Consequences

Avoid duplicate rule implementations and UI-only privacy enforcement. Timeout policies and configuration validation need deliberate design. Do not add abstract strategy classes unless behavior variation warrants them. Details of the original rules remain provisional, as documented in GAME_RULES.md.
