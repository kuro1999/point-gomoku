# ADR 0001 — Java desktop first, browser editions later

Date: 2026-12-15. Status: Accepted.

## Context

The developer knows Java/OOP and wants practical software engineering experience, a polished but static board game, and a future portfolio. JavaFX is new; the GUI may receive substantial AI assistance. Hotseat, LAN and online are incremental milestones.

## Decision

Use Java 25 LTS, IntelliJ IDEA, JavaFX and CSS for Windows hotseat. Later implement LAN and internet play through a browser frontend and a Java server, reusing core/application as far as practical. No native desktop LAN client or Linux/macOS desktop distribution is required. Defer web frameworks and deployment.

## Consequences

JavaFX is appropriate for a static board and simple animations without a game engine. The later web UI will be new code; the domain is reusable rather than the desktop UI. Keep the core portable. JavaFX dependency and packaging are not required until the desktop milestone.
