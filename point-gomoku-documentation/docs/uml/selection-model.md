# Position Selection — implemented model

Status: implemented in `35cea69`, locally verified with 42 selection test invocations (92 total); PR and CI pending. Package `io.github.kuro1999.pointgomoku.core.selection`.

```mermaid
classDiagram
    class SelectionValidator {
        -int requiredCount
        +SelectionValidator(int requiredCount)
        +validate(Board board, List~Position~ positions) SelectionResult
        -sameRow(List~Position~ positions) boolean
        -sameCol(List~Position~ positions) boolean
        -sameDiagonalPrimary(List~Position~ positions) boolean
        -sameDiagonalSecondary(List~Position~ positions) boolean
        -consecutive(List~Position~ positions) SelectionResult
    }
    class SelectionResult {
        <<enumeration>>
        VALID
        WRONG_COUNT
        NULL_POSITION
        DUPLICATE_POSITION
        OUTSIDE_BOARD
        OCCUPIED_POSITION
        NOT_ALIGNED
        NOT_CONSECUTIVE
    }
    class Board {
        +isInside(Position position) boolean
        +isEmpty(Position position) boolean
    }
    class Position {
        +row() int
        +col() int
    }
    SelectionValidator ..> Board : reads
    SelectionValidator ..> Position : validates
    SelectionValidator ..> SelectionResult : returns
```

## Public contract and precedence

Constructor rejects non-positive counts with `IllegalArgumentException`. The field is final. `validate` requires non-null board and list (otherwise `NullPointerException`). It returns the first applicable result in this order:

1. `WRONG_COUNT`: list size differs from required count.
2. `NULL_POSITION`: any list entry is null.
3. `DUPLICATE_POSITION`: equal positions occur more than once.
4. `OUTSIDE_BOARD`: any position is outside the board.
5. `OCCUPIED_POSITION`: any position contains a stone.
6. `NOT_ALIGNED`: no allowed straight-line direction contains all positions.
7. `NOT_CONSECUTIVE`: aligned positions have a gap.
8. `VALID`: all checks pass.

Neither board nor list is changed. All bounds are checked before any occupancy check. A one-position selection is permitted by this validator; game configuration may impose additional restrictions later.

## Geometric algorithm

After uniqueness and bounds checks, compare each position to the first position's row, column, row minus column or row plus column. These invariants identify horizontal, vertical and the two 45-degree diagonal directions. For horizontal/diagonal selections scan the minimum and maximum column; for vertical selections scan the minimum and maximum row. The positions are consecutive exactly when `max - min == requiredCount - 1`. Distinct integer coordinates on the allowed line make this sufficient. No sorting or input mutation is necessary. Geometry uses O(n) time and O(1) auxiliary space; the whole validator uses expected O(n) time and O(n) auxiliary space for the uniqueness set.

```mermaid
flowchart TD
  A[Check arguments and count] --> B[Check null elements and duplicates]
  B --> C[Check all bounds]
  C --> D[Check all cells empty]
  D --> E{Allowed alignment?}
  E -->|No| F[NOT_ALIGNED]
  E -->|Yes| G{Span equals count minus one?}
  G -->|No| H[NOT_CONSECUTIVE]
  G -->|Yes| I[VALID]
```

Each early validation stage returns its corresponding error if unsuccessful. This diagram documents the implemented project contract, not independent verification of the original broadcast rules. No bidding, turn management, placement, timing or UI is implemented here.
