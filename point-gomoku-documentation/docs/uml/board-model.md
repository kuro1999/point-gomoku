# Board model — initial design sketch

Status: proposal for the first coding slice, not implemented or finalized. Use the diagram to discuss responsibilities, not as a requirement to generate every method now.

```mermaid
classDiagram
    class Position {
        <<record>>
        +int row
        +int column
    }
    class Stone {
        <<enumeration>>
        EMPTY
        BLACK
        WHITE
    }
    class Board {
        -int size
        -Stone[][] cells
    }
    Board ..> Position : uses coordinates
    Board --> Stone : stores cell states
```

## Proposed invariants

Board size is positive; each valid coordinate maps to exactly one cell; all cells are initially EMPTY; a placement accepts BLACK or WHITE only, never overwrites an occupied cell, and rejects invalid positions without mutation. The backing array is not exposed. Position uses zero-based coordinates and value equality; bounds depend on the board. No JavaFX or game-round logic in these types.

## First implementation exercise

Start with a test that a newly constructed board has empty cells (including corners). Agree on minimal method names and exception behavior with the developer. Create only the production code needed to make the test compile and fail, then pass. Continue with invalid size, bounds, successful placement, overwrite prevention and null/EMPTY cases. A record and enum need not have artificial tests solely for coverage.

The diagram intentionally omits methods and other game classes until they are needed. Generic board behavior is independent of the still-unverified Classic rules.
