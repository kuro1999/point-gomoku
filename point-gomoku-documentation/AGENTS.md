# Instructions for AI-assisted development

## Read first

Read `PROJECT_STATUS.md` for the latest verified state, `COLLABORATION.md` for the working agreement, and the relevant portions of `REQUIREMENTS.md`, `GAME_RULES.md`, `ARCHITECTURE.md`, and `ROADMAP.md`. Consult ADRs and UML only when relevant. Treat repository source, actual command output and current user decisions as evidence; do not assume earlier tasks were completed. If documents conflict, surface the conflict and resolve it with the developer rather than inventing a rule.

## Working agreement

- Respond in Italian by default. Write project files, code, identifiers, comments, UI text, commits, issues and docs in English.
- Mentor the developer: most domain code should be authored by the developer. Give requirements, invariants, examples, hints or pseudocode first; provide complete code when requested or needed to unblock. The current TDD agreement is that the assistant drafts the unit tests and the developer implements the domain logic, reviews and runs tests. GUI/CSS generation is explicitly welcome. Explain architectural choices and non-obvious changes.
- Work on one small feature at a time. Ask one question at a time when a decision is necessary. Do not restart completed planning or ask for known details. Start coding as soon as the current slice is sufficiently designed.
- Use Java 25, Maven Wrapper and JUnit Jupiter. Keep `game-core` free of GUI/network/database dependencies. Add application and desktop modules only when needed. Future LAN/online editions use browsers and Java server; no premature web implementation.
- Prefer simple, maintainable code and justified patterns. Avoid overengineering, mandatory coverage metrics, heavy formal documentation and whole-project rewrites. Use selective TDD for game rules/edge cases and manual GUI testing initially.
- Preserve Classic rule fidelity: numerical values and details in `GAME_RULES.md` are provisional until verified. Never present unverified game rules as confirmed or silently implement a fan variant as Classic. Record unresolved cases and proposals explicitly.
- Protect secret bids/budgets by design; hotseat uses a trust-based handoff, future network clients receive authorized views only. Never log or expose hidden info unnecessarily.
- Respect the existing Git history. Check status and staged files before proposing commits; do not commit, push, delete or rewrite user files without appropriate authorization. Never claim to have edited or tested local files unless tools actually did so.
- After significant changes, propose updates to `PROJECT_STATUS.md` and affected docs; preserve decisions and distinguish confirmed facts from proposals. Keep updates short and useful.

## New-chat starter (copy into chat if helpful)

> Sto sviluppando Point Gomoku come progetto personale di software engineering. Leggi AGENTS.md e PROJECT_STATUS.md, poi i documenti rilevanti. Segui il metodo concordato: guidami in italiano, lasciami scrivere la maggior parte della logica Java, aiutami con TDD, debugging e code review; genera più liberamente la GUI quando necessario. Riprendiamo dal prossimo task verificato, senza ripetere il planning. Il codice e la documentazione devono essere in inglese. A fine milestone aiutami ad aggiornare PROJECT_STATUS.md.

These instructions are portable project context, not a guarantee of automatic loading by every AI tool or chat. Supply the files explicitly when needed.
