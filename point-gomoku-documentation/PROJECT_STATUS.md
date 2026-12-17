# Project status and handoff

Last recorded evidence: 2026-12-17 (Git status and GitHub Actions screenshots). Current milestone: **v0.1.0-SNAPSHOT — Core Engine**.

## Verified state

- Windows 11, PowerShell 5.1, IntelliJ IDEA; Java runtime and compiler Eclipse Temurin 25.0.1 LTS. `JAVA_HOME` points to `C:\Program Files\Eclipse Adoptium\jdk-25.0.1.8-hotspot`.
- Repository root: `point-gomoku/` (local path is machine-specific). GitHub username: `kuro1999`.
- Parent POM `io.github.kuro1999:point-gomoku:0.1.0-SNAPSHOT`, packaging `pom`; `game-core` child module, packaging `jar`. Other modules have not been observed.
- Maven Wrapper 3.9.11, compiler plugin 3.14.1, Surefire 3.5.4; JUnit Jupiter 5.14.4 configured during setup. Actual POM changes since setup have not been inspected.
- First Git commit: `ab705e3`. Latest observed HEAD: `da26022` on `main`, synchronized with `origin/main`, working tree clean. Remote: `https://github.com/kuro1999/point-gomoku.git`. Documentation lives in `point-gomoku-documentation/`. Board Model merged in PR #1 (`63e9db8`); CI merged in PR #2 (`da26022`).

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

## Last verified build

Command (repository root, Windows): `.\mvnw.cmd clean verify`.

| Suite | Tests | Failures | Errors | Skipped |
| --- | ---: | ---: | ---: | ---: |
| BoardTest | 45 | 0 | 0 | 0 |
| PositionTest | 5 | 0 | 0 | 0 |
| Total | 50 | 0 | 0 | 0 |

- Reactor: parent and `game-core` SUCCESS; overall `BUILD SUCCESS` (2.292 s on `main`, 2026-12-16 01:17:52 +01:00).
- Compiled three production sources and two test sources with Java release 25.
- Produced `game-core/target/game-core-0.1.0-SNAPSHOT.jar`.
- Existing Guice `sun.misc.Unsafe` deprecation warning remains non-blocking; no missing-test-resources fix is needed.
- Evidence: developer-supplied source snippets and terminal log, not an independent run by the assistant. No measured coverage percentage is available.

## Learning progress

The developer has practiced records/value equality, enums, encapsulation, fixed versus mutable state, guard clauses and early return, unchecked exceptions, DRY and command-query separation. JUnit practice includes `@Test`, expected/actual assertions, Arrange-Act-Assert, `assertThrows` with lambdas, `@ValueSource`, `@CsvSource`, `@EnumSource`, boundary analysis and Red-Green-Refactor. A hardcoded board size and an unconditional throw after mutation were identified and corrected. Continue with larger, manageable TDD slices and hints before full domain implementations; no need to repeat these introductory exercises.

## Completed infrastructure — Continuous Integration

- `.github/workflows/ci.yml` added in commit `4b8a14a`, merged through PR #2 on 2026-12-17 (`da26022`). Workflow uses an Ubuntu runner, Eclipse Temurin Java 25, Maven caching and `./mvnw --batch-mode clean verify`; triggers on pushes to `main` and pull requests targeting `main`.
- First PR workflow attempt failed while downloading Maven 3.9.11 via the wrapper; retry of the same commit succeeded (23 s total, Build and Test job 17 s). Exact download failure cause not established. No workflow changes needed for the retry.
- The successful PR run is confirmed by screenshot; the CI log's exact test count and the post-merge push run have not been independently observed in the supplied evidence. The latest confirmed local suite contains 50 passing tests.
- Git recovery: a duplicate local commit `cdbe8b8` had the same tracked content as remote commit `4b8a14a`. A backup branch `backup/setup-ci-local` was retained and the working branch was aligned with the remote. The local and remote CI feature branches have since been removed. The backup and `origin/feature/board-model` remain in the last observed branch listing.

## Immediate next action — close infrastructure setup

1. Check the CI run triggered by the merge push to `main`, including the Maven test summary.
2. Optionally clean up redundant branches only after verifying their contents/integration; preserve the backup if in doubt. Do not force-push or rewrite main.
3. Review and commit the documentation update, preferably through a small documentation branch and PR. Continue with Classic selection rule verification, then Position Selection. No additional CI tooling is required now.

## Next feature — Position Selection

After closing the CI/documentation milestone, use a small feature branch (suggested: `feature/position-selection`). Read [GAME_RULES.md](GAME_RULES.md), particularly the selection rules and unresolved questions, before locking Classic behavior. The intended scope is selection validation: required count, no duplicates, in-bounds and empty cells, straight alignment, consecutive positions, horizontal/vertical/diagonal directions, including boundaries. Confirm the original selection rules (including whether all directions are permitted and any ordering constraints) before writing rule-dependent tests. Keep selection validation separate from `Board` and do not implement bidding yet. Agree on the minimal API with the developer; let them write the logic and tests with guidance.

## Open decisions

- Verify authentic Classic rules and open questions in [GAME_RULES.md](GAME_RULES.md); board implementation does not authenticate the original rules.
- Selection API, error reporting and exact rule semantics; remaining core domain design.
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
