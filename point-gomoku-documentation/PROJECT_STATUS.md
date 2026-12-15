# Project status and handoff

Last recorded evidence: 2026-12-15. Current milestone: **v0.1.0-SNAPSHOT — Core Engine**.

## Verified state

- Windows 11, PowerShell 5.1, IntelliJ IDEA; Java runtime and compiler Eclipse Temurin 25.0.1 LTS. `JAVA_HOME` points to `C:\Program Files\Eclipse Adoptium\jdk-25.0.1.8-hotspot`.
- Repository root: `point-gomoku/` (local path is machine-specific). GitHub username: `kuro1999`.
- Parent POM `io.github.kuro1999:point-gomoku:0.1.0-SNAPSHOT`, packaging `pom`; `game-core` child module, packaging `jar`. Other modules are not created yet in the last observed state.
- Maven Wrapper 3.9.11, compiler plugin 3.14.1, Surefire 3.5.4; configured JUnit Jupiter version 5.14.4 in the proposed parent POM. Verify actual POM if it changes.
- `.\mvnw.cmd clean verify` reported `BUILD SUCCESS` for parent and core, total 2.374 s. Build logged `No tests to run`; no engine or real tests implemented at that point. Guice `sun.misc.Unsafe` deprecation warning was non-blocking.
- Git branch `main`; first commit `ab705e3` — `chore: initialize Maven multi-module project`. Initial commit includes `.idea` files despite the ignore rule and wrapper script without executable index bit.

## To verify before continuing

The developer acknowledged the instructions for repository cleanup and GitHub publishing; actual command output was not supplied. Do not assume the second commit or push succeeded. Check:

```powershell
git status --short --branch
git log -3 --oneline
git remote -v
git ls-files .idea
git ls-files --stage mvnw
```

Expected conventions: `.idea/` and `target/` ignored, no tracked `.idea` files, `.gitattributes` for LF/CRLF, `mvnw` index mode `100755`, wrapper files tracked, optional origin `https://github.com/kuro1999/point-gomoku.git`. If cleanup is still pending, follow the previously agreed steps (remove IDE files from index only, normalize line endings, set wrapper executable bit, commit). Do not re-add an existing remote or rewrite history unnecessarily. The user may prefer to keep the repository private until ready.

## Immediate next action

1. Copy the project documentation into the existing repository root, review it and commit it (`docs: record project plan and development workflow`).
2. Finish/verify Git conventions and GitHub remote if not already done. Do not block core coding on remote hosting if unnecessary.
3. Create `feature/board-model` from an appropriate clean `main` (or use it if already created).
4. Begin the first coding slice in `game-core`: `Position`, `Stone`, `Board`. Read [docs/uml/board-model.md](docs/uml/board-model.md). Agree only the minimal API and one first failing test. The developer writes most implementation; guide step by step.
5. Run the first real JUnit test with Maven, then expand the board behavior and edge cases. Verify original game rules before implementing rule-dependent features, not before generic board work.

## Open decisions

- Verify authentic Classic rules and all open questions in [GAME_RULES.md](GAME_RULES.md).
- Board API, exception semantics and package layout details beyond the agreed base.
- Custom numeric limits, automatic timeout fallback and public reveal timing.
- Exact JavaFX version and GUI implementation (v0.2), license before public distribution, future networking stack (v2.0).

## Handoff update template

Replace or extend this section after each meaningful milestone. Keep the current state concise and evidence-based.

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
