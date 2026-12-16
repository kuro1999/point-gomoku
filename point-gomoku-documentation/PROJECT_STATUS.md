# Project status and handoff

Last recorded evidence: 2026-12-16, 01:06:44 +01:00. Current milestone: **v0.1.0-SNAPSHOT — Core Engine**.

## Verified state

- Windows 11, PowerShell 5.1, IntelliJ IDEA; Java runtime and compiler Eclipse Temurin 25.0.1 LTS. `JAVA_HOME` points to `C:\Program Files\Eclipse Adoptium\jdk-25.0.1.8-hotspot`.
- Repository root: `point-gomoku/` (local path is machine-specific). GitHub username: `kuro1999`.
- Parent POM `io.github.kuro1999:point-gomoku:0.1.0-SNAPSHOT`, packaging `pom`; `game-core` child module, packaging `jar`. Other modules have not been observed.
- Maven Wrapper 3.9.11, compiler plugin 3.14.1, Surefire 3.5.4; JUnit Jupiter 5.14.4 configured during setup. Actual POM changes since setup have not been inspected.
- First confirmed Git commit: `ab705e3` — `chore: initialize Maven multi-module project` on `main`. The developer reports having inserted the planning documentation. Later commit hashes, active branch, remote and merge status have not been supplied.

## Completed feature — Board Model

Implementation and code review completed; local build and tests verified by the developer's Maven output. Integration into `main` remains to be verified.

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

- Reactor: parent and `game-core` SUCCESS; overall `BUILD SUCCESS` (2.446 s).
- Compiled three production sources and two test sources with Java release 25.
- Produced `game-core/target/game-core-0.1.0-SNAPSHOT.jar`.
- Existing Guice `sun.misc.Unsafe` deprecation warning remains non-blocking; no missing-test-resources fix is needed.
- Evidence: developer-supplied source snippets and terminal log, not an independent run by the assistant. No measured coverage percentage is available.

## Learning progress

The developer has practiced records/value equality, enums, encapsulation, fixed versus mutable state, guard clauses and early return, unchecked exceptions, DRY and command-query separation. JUnit practice includes `@Test`, expected/actual assertions, Arrange-Act-Assert, `assertThrows` with lambdas, `@ValueSource`, `@CsvSource`, `@EnumSource`, boundary analysis and Red-Green-Refactor. A hardcoded board size and an unconditional throw after mutation were identified and corrected. Continue with larger, manageable TDD slices and hints before full domain implementations; no need to repeat these introductory exercises.

## Immediate next action — close Board Model

1. Verify actual active branch, clean/staged state, and remote using `git status --short --branch`, `git log -3 --oneline` and `git remote -v`. Intended feature branch: `feature/board-model`; actual branch is not confirmed.
2. Copy the updated documentation into the existing repository. Review the diff, stage only intended files, and commit the tested board feature and documentation (e.g. `feat(core): add board model` and `docs: update board model milestone`, or a single coherent feature commit).
3. If a remote is configured, push the feature branch and open a PR into `main`; merge only after review and successful verification. Otherwise complete a local merge after verification. Record the actual commit/merge evidence here; do not assume completion.
4. Check any remaining setup conventions as needed (`git ls-files .idea`, `git ls-files --stage mvnw`): `.idea/` and `target/` ignored, no tracked `.idea` files, `.gitattributes` for LF/CRLF, `mvnw` index mode `100755`, wrapper files tracked. Remote setup, cleanup and GitHub Actions are not confirmed.

## Next feature — Position Selection

After closing Board Model, use a small feature branch (suggested: `feature/position-selection`). Read [GAME_RULES.md](GAME_RULES.md), particularly the selection rules and unresolved questions, before locking Classic behavior. The intended scope is selection validation: required count, no duplicates, in-bounds and empty cells, straight alignment, consecutive positions, horizontal/vertical/diagonal directions, including boundaries. Confirm the original selection rules (including whether all directions are permitted and any ordering constraints) before writing rule-dependent tests. Keep selection validation separate from `Board` and do not implement bidding yet. Agree on the minimal API with the developer; let them write the logic and tests with guidance.

## Open decisions

- Verify authentic Classic rules and open questions in [GAME_RULES.md](GAME_RULES.md); board implementation does not authenticate the original rules.
- Selection API, error reporting and exact rule semantics; remaining core domain design.
- Custom numeric limits, automatic timeout fallback and public reveal timing.
- Exact JavaFX version and GUI implementation (v0.2), license before public distribution, future networking stack (v2.0).
- Repository cleanup, current branch/commit, GitHub push, merge and CI status remain unverified.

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
