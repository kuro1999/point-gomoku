# Collaboration and engineering workflow

## Learning agreement

The developer owns the project and wants to learn by writing most domain code personally. The assistant acts as a mentor, reviewer and debugging partner, not an autonomous replacement. The developer already knows Java/OOP and some design patterns, has previous C experience, limited Python experience, has used JUnit but not TDD, and has worked with (not created) Maven multi-module projects. JavaFX is new territory.

| Activity | Developer | Assistant |
| --- | --- | --- |
| Domain implementation | Writes most code | Requirements, hints, pseudocode, review; complete code when requested or needed to unblock |
| Architecture/design | Reasons about alternatives and chooses | Explains trade-offs, sketches minimal UML and suggests appropriate patterns |
| TDD/testing | Reviews and runs tests; implements domain logic | Writes the agreed JUnit tests, explains cases and red/green/refactor; reviews results |
| Debugging | Runs commands, shares output, investigates | Diagnoses from evidence; gives focused steps and explains causes |
| JavaFX/CSS | Integrates and understands controller/application boundaries | May generate substantial GUI/layout/styling/animation code |
| Documentation | Reviews decisions and keeps repo current | Drafts and updates English project docs |
| Maven/Git/CI | Executes and learns workflow | Provides step-by-step commands and explanations |

Use Italian in conversation; all project artifacts (code, identifiers, comments, Javadoc, UI, documentation, issues, commits) are English. Default to one manageable step at a time; when planning, one question at a time. Avoid asking for details already provided. Do not prolong planning when a concrete implementation task can begin. If the developer asks for a full implementation, provide it and explain the key decisions; otherwise do not spoil the learning exercise by generating the whole engine.

## Per-feature workflow (just-in-time design)

1. Pick a small feature from the roadmap. Agree its observable behavior and verify relevant game rules if necessary.
2. Sketch only the necessary types, responsibilities, invariants and interfaces; use UML if it clarifies the task. Avoid designing unrelated future components.
3. For essential domain behavior, agree observable cases and let the assistant draft tests in manageable blocks. Run them (RED where behavior is missing); the developer implements the behavior (GREEN), then refactors only where useful.
4. Review the developer's code, identify correctness issues before style, and run tests. Use hints first; give direct code when useful or requested.
5. Commit a coherent increment, update docs only where decisions or progress changed, and select the next task.

An illustrative effort split from planning was 15% design, 60% coding, 20% tests/refactoring, 5% documentation; this is not a target or metric. No rigid sprints, ceremonies, formal SRS, exhaustive class diagrams or mandatory coverage thresholds.

## Testing policy

Use JUnit Jupiter for core rules, meaningful invalid inputs and edge cases. Apply TDD selectively for board/selection, auction resolution/ties, point budgets, winning conditions and other crucial behavior. Test configuration and essential game transitions where relevant. Manual JavaFX/UI/audio checks initially. No compulsory GUI automation, coverage percentages or quality gates. Future networking gets focused integration tests when introduced. A successful build without tests is not proof of rule correctness.

From the root on Windows:

```powershell
.\mvnw.cmd test
.\mvnw.cmd clean verify
```

Do not commit a failing build to `main`. Feature work can contain intermediate changes locally; prefer coherent commits and verify before merge. GitHub Actions is configured in `.github/workflows/ci.yml` and runs the Maven Wrapper build and tests on Ubuntu with Java 25 for pushes to main and PRs targeting main. Check the CI result and Maven test summary before merging; required branch protection is not yet confirmed. A transient download failure can be retried before changing the workflow; diagnose persistent failures from logs.

## Git workflow

Use `main` as the stable branch and short feature branches, e.g. `feature/board-model`. Use GitHub Issues as a lightweight backlog; a project board is optional, not mandatory. Review staged files before commits. Keep generated `target/`, IDE metadata and local secrets out of version control; include Maven Wrapper files and repository conventions.

Conventional Commit examples:

```text
feat(core): add board model
fix(core): reject occupied positions
test(core): cover board boundaries
docs: update game rules
chore: configure repository conventions
refactor(core): simplify position validation
```

Use an English README and meaningful release notes when appropriate. Keep the repository private during early development if following the earlier suggestion; public visibility is a later choice, not a verified current state.

## Maintaining portable context

`PROJECT_STATUS.md` is the mutable handoff: update verified state, active branch/commit, current work, test results, open decisions and next action after each meaningful milestone. Update requirements/rules/architecture only when they change; record important new architectural choices in ADRs. Keep docs in Git so they move with the project. Do not write unverified success as completed. See [AGENTS.md](AGENTS.md) for instructions to a new assistant. The user can upload these files or point an authorized coding assistant at the repository; the documents do not automatically sync chat context or grant repository access.
