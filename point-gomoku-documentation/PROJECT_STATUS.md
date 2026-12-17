# Project status and handoff

Last recorded evidence: 2026-12-17 (22:22:52 +01:00 local build, subsequent Git commit and status). Current milestone: **v0.1.0-SNAPSHOT — Core Engine**.

## Verified state

- Windows 11, PowerShell 5.1, IntelliJ IDEA; Java runtime and compiler Eclipse Temurin 25.0.1 LTS. `JAVA_HOME` points to `C:\Program Files\Eclipse Adoptium\jdk-25.0.1.8-hotspot`.
- Repository root: `point-gomoku/` (local path is machine-specific). GitHub username: `kuro1999`.
- Parent POM `io.github.kuro1999:point-gomoku:0.1.0-SNAPSHOT`, packaging `pom`; `game-core` child module, packaging `jar`. Other modules have not been observed.
- Maven Wrapper 3.9.11, compiler plugin 3.14.1, Surefire 3.5.4; JUnit Jupiter 5.14.4 configured during setup. Actual POM changes since setup have not been inspected.
- First Git commit: `ab705e3`. Latest observed HEAD: `35cea69` on `feature/position-selection`, working tree clean after the code commit. `main` and `origin/main` both point to `ad25f39` (documentation updated). Remote: `https://github.com/kuro1999/point-gomoku.git`. Documentation lives in `point-gomoku-documentation/`. Board Model merged in PR #1 (`63e9db8`); CI merged in PR #2 (`da26022`).

## Completed feature — Board Model

Implementation and code review completed; merged in PR #1 (`63e9db8`). The developer verified all 50 tests again on `main` on 2026-12-16.

All production types are in `io.github.kuro1999.pointgomoku.core.board`:

| File | Implemented behavior |
| --- | --- |
| `Position.java` | Immutable record with `int row` and `int col`; value equality; zero-based coordinates, no board-dependent validation |
| `Stone.java` | Public enum `EMPTY`, `WHITE`, `BLACK` |
| `Board.java` | Fixed positive size, private square matrix initialized to `EMPTY`, coordinate checks, reading, empty-cell query, validated placement with no overwrite |
| `PositionTest.java` | Five checks of coordinate storage and value semantics |
| `BoardTest.java` | 45 test invocations covering dimensions, initialization, boundaries, nulls, reads, emptiness and placement |

See [docs/uml/board-model.md](docs/uml/board-model.md) for the implemented API, exception contract and invariants. `Board` does not enforce Classic-specific selection, auctions, turns or win rules.

## Implemented feature — Position Selection

Code commit `35cea69`: `feat(core): implement position selection validation with unit tests`. Local implementation and code review completed; documentation, push, pull request, CI and merge are pending.

Package `io.github.kuro1999.pointgomoku.core.selection`:

- `SelectionValidator`: immutable positive required count; `validate(Board, List<Position>)` returns a `SelectionResult`. Checks null arguments, count, null elements, duplicates, all bounds, all occupancy, alignment and consecutivity, in that order. Does not mutate board or input. Supports any positive selection count subject to board geometry; one position is valid if empty and in bounds.
- `SelectionResult`: `VALID`, `WRONG_COUNT`, `NULL_POSITION`, `DUPLICATE_POSITION`, `OUTSIDE_BOARD`, `OCCUPIED_POSITION`, `NOT_ALIGNED`, `NOT_CONSECUTIVE`.
- `SelectionValidatorTest`: 42 test invocations including structural checks, boundaries, both stone colors, error precedence, four directions, order, gaps, custom counts and absence of mutation.
- Algorithm uses a `HashSet` for uniqueness, constant row/column or diagonal coordinate expressions for alignment, and max-minus-min equal to count-minus-one for consecutivity. Expected O(n) time and O(n) auxiliary space overall; geometry O(n) time and O(1) space. No sorting. The developer elected to retain the current `consecutive` method instead of extracting more helpers.
- See [selection model](docs/uml/selection-model.md). Implemented selection behavior is the agreed project contract, not independent proof of the authentic Classic rules.

## Last verified build

Command (repository root, Windows): `.\mvnw.cmd clean verify`.

| Suite | Tests | Failures | Errors | Skipped |
| --- | ---: | ---: | ---: | ---: |
| BoardTest | 45 | 0 | 0 | 0 |
| PositionTest | 5 | 0 | 0 | 0 |
| SelectionValidatorTest | 42 | 0 | 0 | 0 |
| Total | 92 | 0 | 0 | 0 |

- Reactor: parent and `game-core` SUCCESS; overall `BUILD SUCCESS` (2.534 s on `feature/position-selection`, 2026-12-17 22:22:52 +01:00).
- Compiled five production sources and three test sources with Java release 25.
- Produced `game-core/target/game-core-0.1.0-SNAPSHOT.jar`.
- Existing Guice `sun.misc.Unsafe` deprecation warning remains non-blocking; no missing-test-resources fix is needed.
- Evidence: developer-supplied source snippets and terminal log, not an independent run by the assistant. No measured coverage percentage is available.

## Learning progress

The developer has practiced records/value equality, enums, encapsulation, fixed versus mutable state, guard clauses and early return, unchecked exceptions, DRY and command-query separation. JUnit practice includes `@Test`, expected/actual assertions, Arrange-Act-Assert, `assertThrows` with lambdas, `@ValueSource`, `@CsvSource`, `@EnumSource`, boundary analysis and Red-Green-Refactor. A hardcoded board size and an unconditional throw after mutation were identified and corrected. Position Selection added collection interfaces, HashSet and record equality, diagonal invariants, linear min/max scans, deterministic error precedence and order independence. The developer now requests that the assistant write the tests while the developer implements domain logic, with hints and reviews as needed.

## Completed infrastructure — Continuous Integration

- `.github/workflows/ci.yml` added in commit `4b8a14a`, merged through PR #2 on 2026-12-17 (`da26022`). Workflow uses an Ubuntu runner, Eclipse Temurin Java 25, Maven caching and `./mvnw --batch-mode clean verify`; triggers on pushes to `main` and pull requests targeting `main`.
- First PR workflow attempt failed while downloading Maven 3.9.11 via the wrapper; retry of the same commit succeeded (23 s total, Build and Test job 17 s). Exact download failure cause not established. No workflow changes needed for the retry.
- The successful PR run is confirmed by screenshot; the CI log's exact test count and the post-merge push run have not been independently observed in the supplied evidence. The latest confirmed local suite contains 92 passing tests; this is not yet a CI result for Position Selection.
- Git recovery: a duplicate local commit `cdbe8b8` had the same tracked content as remote commit `4b8a14a`. A backup branch `backup/setup-ci-local` was retained and the working branch was aligned with the remote. The local and remote CI feature branches have since been removed. The backup and `origin/feature/board-model` were present in the last full branch listing; subsequent cleanup was suggested but not confirmed.

## Immediate next action — close Position Selection

1. Review and commit this documentation update separately on `feature/position-selection`.
2. Push the branch, open a PR targeting `main` (likely #3; verify actual number), confirm CI success and the 92-test Maven summary on Ubuntu, then merge and synchronize locally.
3. Check post-merge CI; optionally clean up branches only after confirming integration. Do not rewrite main.

## Next feature — Auction System

Verify original bidding rules and document sources and unresolved cases in [GAME_RULES.md](GAME_RULES.md) before fixing auction semantics. Decide minimal bid representation, validation against selected positions and available budget, per-position winners and tie handling, and the result/placement boundary. Do not assume provisional minimum bids, tie rules, spending, or regeneration values are authentic. Keep bid privacy and later point management in mind without implementing UI/networking. Assistant drafts tests; developer implements the agreed domain logic.

## Open decisions

- Verify authentic Classic rules and open questions in [GAME_RULES.md](GAME_RULES.md); board implementation does not authenticate the original rules.
- Remaining core domain design: auction API, budget management, win detection and state transitions; verify original selection rules independently if necessary.
- Custom numeric limits, automatic timeout fallback and public reveal timing.
- Exact JavaFX version and GUI implementation (v0.2), license before public distribution, future networking stack (v2.0).
- Optional redundant branch cleanup, post-merge CI run and exact remote test count remain to be checked. The last observed main commit and both merges are verified.

## Handoff update template

Replace or extend the current-state sections after each meaningful milestone. Keep the current state concise and evidence-based.

```text
Date:
Milestone:
Branch / commit:
Completed (verified):
Current files / work:
Last command and result:
Decisions changed / ADR:
Open questions or blockers:
Next small task:
```

For a new chat, provide this file plus [AGENTS.md](AGENTS.md) and the documentation relevant to the task. Include actual source files or authorized repo access when review depends on code. A new chat cannot infer the current local filesystem merely from this status file.
