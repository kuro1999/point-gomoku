# Point Gomoku

An independent, fan-made, two-player strategy board game inspired by Point Gomoku from *The Devil's Plan*. Players compete to place stones through auctions and manage a limited point budget. The project is also a hands-on software engineering learning and portfolio project.

## Project status

**In development — v0.1.0-SNAPSHOT (Core Engine).** The generic Board Model (`Position`, `Stone`, `Board`) is implemented and locally verified: 50 JUnit test invocations passed on 2026-12-16. Board Model is merged in PR #1. Continuous Integration is configured and merged in PR #2; the PR workflow succeeded on Ubuntu after a retry. Position Selection is implemented in commit `35cea69` on `feature/position-selection`; all 92 local test invocations passed on 2026-12-17. Integration through a pull request and CI is pending. The auction system, remaining gameplay engine and UI are not implemented yet. See [PROJECT_STATUS.md](PROJECT_STATUS.md) for the latest handoff.

## Vision

- v1.0: Windows desktop application with local hotseat play, Classic and Custom modes, and a polished JavaFX interface.
- v2.0: browser-based LAN play with a local Java server.
- v3.0: browser-based online play with a remote server.

The Java domain and application layers should be reusable across these editions. No web stack or network service is required for the initial desktop release.

## Technology

Java 25 LTS (Eclipse Temurin), Maven multi-module build with Maven Wrapper, JUnit Jupiter, IntelliJ IDEA, Git/GitHub. JavaFX and CSS are planned for the desktop module. GitHub Actions runs automated builds and tests on pushes to main and pull requests targeting main. The desktop target is Windows; the core is OS-independent.

## Build and test

Prerequisite: JDK 25; a global Maven installation is not required. Run from the repository root in PowerShell:

```powershell
.\mvnw.cmd --version
.\mvnw.cmd clean verify
```

On Linux/macOS, for the portable core build or CI, use `./mvnw clean verify` once the wrapper executable bit is set. There is no runnable game yet; `game-core` produces a library JAR, not a desktop executable.

## Project documentation

| File | Purpose |
| --- | --- |
| [REQUIREMENTS.md](REQUIREMENTS.md) | Product scope, functional and quality requirements |
| [GAME_RULES.md](GAME_RULES.md) | Provisional rules, open questions, validation and edge cases |
| [ARCHITECTURE.md](ARCHITECTURE.md) | Module boundaries and evolving technical design |
| [ROADMAP.md](ROADMAP.md) | Releases, milestones and completion criteria |
| [COLLABORATION.md](COLLABORATION.md) | Learning workflow, testing, Git and documentation practices |
| [PROJECT_STATUS.md](PROJECT_STATUS.md) | Current verified state and next steps |
| [AGENTS.md](AGENTS.md) | Portable instructions for AI-assisted development |
| [docs/adr/](docs/adr/) | Significant architectural decisions |
| [docs/uml/](docs/uml/) | Lightweight, evolving design diagrams |

## Project principles

Keep it simple, implement only what the current release needs, separate responsibilities, and prefer tested domain rules over speculative abstractions. Code, comments, commits, issues, documentation and UI are in English. Development conversations can be in Italian.

## Attribution and licensing

Unofficial fan project; not affiliated with or endorsed by Netflix or the show's creators. The project should use original or appropriately licensed assets and avoid copying proprietary branding, media or interface assets. A repository license has not yet been selected; decide it before public distribution. This notice is not a license grant.
