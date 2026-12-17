# Architecture

Status: agreed high-level design; detailed class design evolves with implementation. The project is a modular monolith, not a distributed system at v1.0.

## Module boundaries

```mermaid
flowchart TD
  D[game-desktop / JavaFX] --> A[game-application / use cases]
  A --> C[game-core / domain]
  W[Future browser frontend] -. HTTP or WebSocket .-> S[Future game-server / Java]
  S -.-> A
```

Arrows indicate dependencies or (browser-to-server only) communication. The parent POM aggregates modules and centralizes common configuration; it is not a runtime component. Create modules when needed, not empty future scaffolding.

| Module | Responsibility | Dependencies |
| --- | --- | --- |
| `game-core` | Board, positions, stones, rules/configuration, bid validation and resolution, budgets, outcome, domain state transitions | JDK only at runtime; JUnit at test scope |
| `game-application` | Use cases, match orchestration, phase timing, player-specific projections, session coordination and statistics | `game-core` |
| `game-desktop` | JavaFX views/controllers, CSS, assets, hotseat handoff, audio and desktop entry point | `game-application`, JavaFX; core types only if deliberately needed |
| `game-server` (future) | Authoritative sessions, browser transport, request validation, remote match lifecycle | Reused application/core; server technology TBD |
| `game-web` (future, naming provisional) | Browser UI and interaction; frontend build/layout TBD | Server API, not direct JavaFX/core runtime |

No dependency from core to application, GUI, transport, persistence or OS-specific code. Application must not depend on JavaFX or server frameworks. The same domain logic is used in all editions; web presentation and communication will require new code. Maven modules are build units, not necessarily JPMS modules or separately deployed processes. JPMS is not required now.

## Repository structure

```text
point-gomoku/
  pom.xml                         # parent + aggregator
  .mvn/wrapper/
  mvnw
  mvnw.cmd
  game-core/
    pom.xml
    src/main/java/io/github/kuro1999/pointgomoku/core/
    src/test/java/io/github/kuro1999/pointgomoku/core/
  game-application/               # create when needed
  game-desktop/                   # create when needed
  .github/workflows/ci.yml
  point-gomoku-documentation/
    docs/adr/
    docs/uml/
    README.md
    REQUIREMENTS.md
    GAME_RULES.md
    ARCHITECTURE.md
    ROADMAP.md
    COLLABORATION.md
    PROJECT_STATUS.md
    AGENTS.md
```

Root coordinates `io.github.kuro1999:point-gomoku:0.1.0-SNAPSHOT`, packaging `pom`; child `game-core` inherits group/version and compiler configuration, packaging `jar`. Java package base `io.github.kuro1999.pointgomoku`. Subpackage names may evolve. The root must not contain application source code. Maven `dependencyManagement` controls versions/scopes but does not add dependencies automatically; `pluginManagement` centralizes plugin configuration.

## Domain design — implemented slices

The board model is implemented in `io.github.kuro1999.pointgomoku.core.board`; 50 test invocations passed on 2026-12-16. See [Board model](docs/uml/board-model.md) for the actual API and invariants. Implemented types:

- `Position`: immutable value object (Java record) with `int row` and `int col`, zero-based; board-specific bounds checked by `Board`.
- `Stone`: enum with `EMPTY`, `BLACK`, `WHITE` (pragmatic cell-state representation; placement of `EMPTY` forbidden).
- `Board`: positive size, private `Stone[][]`, initialized empty, checks bounds and occupancy, prevents overwrites and does not expose mutable internal arrays.

Position selection is implemented separately in `io.github.kuro1999.pointgomoku.core.selection` (code commit `35cea69`, integration pending). `SelectionValidator` accepts a positive required count and validates a `List<Position>` against `Board`, returning a `SelectionResult` enum with deterministic error precedence. It does not mutate the inputs, select positions for a player, or orchestrate rounds. The geometric rules permit horizontal, vertical and both 45-degree diagonal lines with no gaps, independent of input order. The count is configurable, not hardcoded to three. See [selection model](docs/uml/selection-model.md) for the actual API and invariants. The full local suite passed 92 tests on 2026-12-17. These project rules still require source-based Classic fidelity checks where unresolved.

Next, verify auction rules and design auction inputs/results. Design `GameConfig`, player budgets, outcome and game state only before their implementation. Classic and Custom use a shared engine. Keep configuration immutable for a match. Avoid putting rule calculations in UI controllers. A finite state machine is a likely fit for game phase transitions, not a mandate to use the State pattern or a framework.

## Commands and private information

The application exposes operations such as starting a match, submitting a selection, submitting bids and observing authorized state. Exact class names/API signatures remain TBD. Model full internal state separately from player-specific read views; a `PlayerView` or equivalent must exclude hidden opponent data, not merely hide fields visually. The public view contains board, selection, phase and permitted results. Post-match aggregate statistics are a separate deliberate disclosure; define whether any aggregate can leak hidden bids during play.

Hotseat is trust-based: a neutral screen hides the private view during handoff. Do not claim local protection against inspection of process memory or files. Future browser clients must never receive the opponent's secrets and should submit commands to an authoritative server rather than directly modifying game state. Authentication, reconnection, concurrency, protocol and deployment are future designs.

## Timing and testing boundaries

Domain rule resolution should be deterministic. Keep wall-clock time, UI animation and sound out of domain logic; later inject a clock or pass timeout events into application coordination as needed. For deterministic automatic timeout actions, define a testable fallback policy. Domain tests focus on rules and edge cases; essential phase transitions can be tested without JavaFX. GUI checks are manual initially.

## Design policy

Use KISS, YAGNI, DRY and SOLID pragmatically. Prefer records, enums and clear classes; introduce interfaces or patterns when an actual variation or dependency boundary justifies them. Use UML and ADRs for significant decisions only. No persistence layer, networking, DI framework, JavaFX dependency or server setup in the first core slice. See [COLLABORATION.md](COLLABORATION.md).
