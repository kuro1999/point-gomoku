# Development roadmap

Agreed incremental approach: Classic engine first, then a minimal playable desktop, then customization and polish. Versions are milestones, not calendar deadlines. Scope and implementation details may evolve through explicit decisions.

## Phase 1 — Windows desktop

| Release | Scope | Exit criteria |
| --- | --- | --- |
| v0.1.0 — Core Engine | Rules verification, domain model, selection, auction, point management, win detection, state machine, targeted JUnit/TDD | Core builds; verified rules and important edge cases tested; complete match flow can be exercised without GUI; unresolved deviations documented |
| v0.2.0 — Playable Prototype | `game-application`, `game-desktop`, minimal JavaFX board and hotseat handoff, Classic play | Two people can complete a match with a basic UI; private state hidden; required Classic timer behavior implemented if verified (full timer UX may follow) |
| v0.3.0 — Custom Mode | Configuration UI, validation, custom rules and privacy/timeout policies | Both modes use same engine; valid configurations playable; invalid configurations rejected |
| v0.4.0 — Features | Menu, names, rules/tutorial, timer UX, end-of-match statistics | Selected features usable; timeouts and stats semantics checked |
| v0.5.0 — Visual Polish | Chess.com-inspired styling, functional animations, sound effects | Readable, resizable and attractive UI; manual play checks |
| v1.0.0 — Desktop Release | Windows packaging, documentation, release artifacts | Clean build, domain tests pass, usable Windows build, README/license/attribution reviewed, GitHub release ready |

## Phase 2 — LAN web edition (v2.0)

Reuse core/application as far as practical. Add Java server and browser UI; two devices on the same local network can join a match. Server owns rules, timers and private state. Select web technologies and connection protocol when this phase begins. Test command validation and essential multi-client behavior. No native desktop LAN client is required under current plan.

## Phase 3 — Online edition (v3.0)

Deploy the web/server edition for play across the internet. Design secure transport, match/session lifecycle, network failure/reconnection handling, deployment and operational constraints at that point. Public exposure requires additional security and privacy considerations. Optional persistent aggregate or per-player statistics may be explored much later; no delivery version is committed.

## v0.1 working backlog

| Status | Work item | Definition of done |
| --- | --- | --- |
| Done | Java/IntelliJ environment | JDK 25 runtime and compiler recognized |
| Done | Maven parent + core module | Parent and child POMs resolve and build |
| Done | JUnit/Surefire and Maven Wrapper configuration | Wrapper runs; 92 JUnit test invocations passed in `clean verify` on 2026-12-17 |
| Done | Initial Git commit | `ab705e3` on `main` |
| Verify | Repository cleanup and conventions | `.idea` no longer tracked, `.gitattributes` added, `mvnw` executable in index, clean working tree |
| Done | GitHub remote / push | `main` synchronized with `origin/main` at `ad25f39` |
| Done | Board Model (`Position`, `Stone`, `Board`) | PR #1 merged; 50 tests passed on main |
| Done | Continuous Integration | PR #2 merged; Ubuntu workflow succeeded on retry; post-merge run still to be checked |
| Verify | CI follow-up | Verify main workflow; optional branch cleanup |
| Ongoing | Classic rule verification | Source log and decisions for unresolved rules, before affected tests; project selection contract implemented |
| Implemented; integration pending | Position selection | Commit `35cea69`; 42 selection tests and 92 total passed locally; docs, PR, CI and merge pending |
| Next feature | Auction system | Verify applicable original rules; bids, ties and placement resolution |
| Pending | Point management | Budget validation, spending, regeneration and rounding |
| Pending | Win detection | Maximal runs, directions, simultaneous outcomes |
| Pending | Game state machine | Round transitions, terminal states, no-legal-move behavior |
| Pending | v0.1 milestone | `clean verify` runs meaningful tests and core flow is demonstrated |

Implementation order may change if a dependency requires it. Verify rules just in time; generic board work can start without resolving all Classic details. See [PROJECT_STATUS.md](PROJECT_STATUS.md) for handoff and [GAME_RULES.md](GAME_RULES.md) for open rule questions.
