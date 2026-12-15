# Product requirements

Status: baseline from the planning conversation, 2026-12-15. Requirement IDs are lightweight references, not a formal traceability matrix. See [GAME_RULES.md](GAME_RULES.md) for provisional numerical defaults and unresolved details.

## Goals and audience

The primary goal is learning through implementation, especially practical Java/OOP, architecture, testing, and eventually networking. The secondary goal is a game that two friends can actually play; a polished public GitHub portfolio project is desirable. The developer writes most of the domain code; AI assistance is welcome for guidance and especially GUI work.

## Functional requirements — Windows desktop v1.0

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-01 | Two human players can complete a local hotseat match on one device. | Must |
| FR-02 | Classic mode reproduces the original Point Gomoku rules with fixed settings, once verified. | Must |
| FR-03 | Custom mode uses the same engine with validated, editable pre-match settings. Settings cannot change during a match. | Must |
| FR-04 | Players can enter names before starting a match. | Must |
| FR-05 | Show the board, current phase, selected auction positions, applicable timer, and only the information the current viewer is allowed to see. | Must |
| FR-06 | Alternate selector roles, validate position selections, collect bids, resolve auctions, place stones, manage budgets and evaluate game outcomes. | Must |
| FR-07 | Classic requires private budgets and bids. Custom supports configurable visibility. Hotseat uses a neutral handoff screen and relies on player honesty. | Must |
| FR-08 | Classic timeout behavior follows the original rules (unverified). Custom supports configurable timers, including disabling them, automatic confirmation (default), forfeiture, and warning-only behavior. | Must |
| FR-09 | Main menu provides new game, mode selection, settings and exit. | Must |
| FR-10 | Provide accessible rules and a tutorial for new players. | Should |
| FR-11 | Display end-of-match statistics without persistent storage: duration, rounds, points spent, auctions won and stones captured/placed. Define precise counting semantics during implementation. | Should |
| FR-12 | Provide sound feedback for important interactions, auctions and match outcomes; keep effects unobtrusive. | Should |
| FR-13 | Polished, readable, modern Chess.com-inspired visual design with simple functional animations and highlights. No advanced 3D or lighting engine. | Should |

## Custom configuration

The agreed configurable fields are board size, initial points, per-round point regeneration, carryover percentage, minimum bid, timers (including timeout policy), winning sequence length, number of auction positions, and visibility of budgets/bids. The original auction tie-break rule and exact-length victory policy remain fixed unless a later decision changes them. Custom defaults and valid ranges must be specified before v0.3. See [GAME_RULES.md](GAME_RULES.md).

## Future scope

| ID | Requirement | Target |
| --- | --- | --- |
| FR-14 | Two browsers connect to a local Java server to play on a LAN. | v2.0 |
| FR-15 | Two browsers connect through the internet to a remote Java server. | v3.0 |
| FR-16 | Persistent aggregate statistics, potentially followed by player-specific statistics and identities. | Later, optional |

The precise web frontend/backend libraries, deployment, identity model and persistent storage design are intentionally deferred. SQLite/JDBC is one possible later local statistics solution, not an installed or required dependency.

Out of current scope: AI opponents, saved/resumable matches, full match history/replays, multiple visual themes, multilingual UI, persistent profiles in v1.0, native macOS/Linux distribution, real-money bidding, microservices. These are not required for initial development. Match history was not selected as a user-facing feature; internal round data may still support essential statistics and game state.

## Non-functional requirements

- **Maintainability:** Java domain has no JavaFX, network, database or OS-specific dependencies. Keep domain, application coordination and presentation separate. Prefer clear names and simple APIs over needless patterns.
- **Correctness:** enforce domain invariants and test important rules and edge cases with JUnit. No mandatory coverage or quality-metric thresholds. Invalid commands should not partially modify state.
- **Privacy:** never expose another player's hidden information in an ordinary view. Hotseat is trust-based, not tamper-proof. Future server must be authoritative and expose only permitted projections to remote clients.
- **Usability:** readable and resizable board, obvious active phase, clear invalid-input feedback and deliberate handoff between players. GUI tested manually initially.
- **Portability and reproducibility:** Maven Wrapper, pinned key build/test versions, JDK 25, Windows desktop packaging later. Core builds independently of OS and GUI.
- **Language:** English for code, comments, documentation, commits, issues and UI; Italian for mentoring conversations.
- **Delivery:** incremental releases, manageable feature branches, minimal documentation, original/licensed assets. No formal Scrum, heavy metrics or speculative infrastructure.

## Release acceptance

A release is ready when its agreed behaviors work, important domain tests pass, known deviations are documented, and build instructions remain accurate. v1.0 should support a complete hotseat match in both modes and include the selected desktop features; any intentionally deferred feature must be documented. See [ROADMAP.md](ROADMAP.md).
