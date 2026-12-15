# Round flow — conceptual state machine

Status: provisional design; verify original rules before committing Classic behavior. UI-only handoff is not a domain state. Names are conceptual, not finalized Java types.

```mermaid
stateDiagram-v2
    [*] --> Selecting
    Selecting --> Bidding: valid selection
    Bidding --> Resolving: both bids submitted
    Resolving --> Evaluating: all awarded stones placed
    Evaluating --> Finished: terminal outcome
    Evaluating --> Selecting: next round / regenerate / alternate selector
    Finished --> [*]
```

Both bids may be submitted sequentially in hotseat or independently in future network play. Resolution happens only when both valid bids are available. Timeout and no-legal-selection handling are pending rule verification and policy design; the diagram intentionally does not commit their transitions yet. See GAME_RULES.md.
