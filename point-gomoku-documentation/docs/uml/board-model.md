# Board model — implemented design

Status: implemented and locally verified on 2026-12-16 (`clean verify`: 50 tests, no failures or errors). Feature integration/merge not yet confirmed. Package: `io.github.kuro1999.pointgomoku.core.board`.

```mermaid
classDiagram
    class Position {
        <<record>>
        +row() int
        +col() int
    }
    class Stone {
        <<enumeration>>
        EMPTY
        WHITE
        BLACK
    }
    class Board {
        -int size
        -Stone[][] cells
        +Board(int size)
        +getSize() int
        +isInside(Position position) boolean
        +getStone(Position position) Stone
        +isEmpty(Position position) boolean
        +placeStone(Position position, Stone stone) void
    }
    Board ..> Position : uses coordinates
    Board --> Stone : stores cell states
```

## Responsibilities and invariants

- `Position` is a record with components `int row` and `int col`. It is immutable, uses value equality and can represent out-of-bounds coordinates. `Board` determines whether a coordinate is valid for its own size.
- `Stone` is a public enum; `EMPTY` explicitly represents a free cell. The enum declaration order has no game semantics.
- `Board` has a fixed positive size and a private final reference to a square `Stone[][]`. All cells start as `EMPTY`, initialized row by row with `Arrays.fill`. The array reference is final, but its cells are mutable. The backing array is not exposed.
- A valid position satisfies `0 <= row < size` and `0 <= col < size`. Only `BLACK` and `WHITE` may be placed, only on an empty cell. Invalid placement does not mutate the board.
- The board is a generic mutable domain component, not a game coordinator. Classic/custom configuration constraints, selection, auctions, turns, victory and thread safety are not implemented here.

## Public API and error contract

| Operation | Behavior | Invalid input |
| --- | --- | --- |
| `Board(int size)` | Construct an empty square board | `IllegalArgumentException` for size <= 0 |
| `getSize()` | Return fixed dimension | None |
| `isInside(Position)` | True for in-bounds coordinates; false for outside | `NullPointerException` for null |
| `getStone(Position)` | Return cell state | `NullPointerException` for null; `IndexOutOfBoundsException` for outside |
| `isEmpty(Position)` | True only for `Stone.EMPTY` | Same as `getStone` |
| `placeStone(Position, Stone)` | Place BLACK or WHITE, return normally | `NullPointerException` for either null; `IllegalArgumentException` for EMPTY; `IndexOutOfBoundsException` for outside with valid stone; `IllegalStateException` for occupied with valid stone |

Current placement validation order: non-null position, non-null stone, non-EMPTY stone, bounds/occupancy via `isEmpty`, then mutation. No promise about a different precedence for multiply invalid input. No removal or reset operation is needed at this stage.

## Internal collaboration

```mermaid
flowchart TD
    P[placeStone] --> E[isEmpty]
    E --> G[getStone]
    G --> I[isInside]
    P --> M[Write cell only after successful validation]
```

`isEmpty` delegates to `getStone`, which validates coordinates via `isInside`. The placement method uses an early return after successful insertion and throws for an occupied position. Queries do not mutate state. All operations on individual cells and size/bounds checks are constant time; construction and storage are quadratic in the board dimension.

## Tests

`PositionTest`: 5 invocations. `BoardTest`: 45 invocations, including parameterized dimension values 1, 5, 10, 19, 25; corners and outside positions; null arguments; both stone colors; and occupied-cell rejection with original stone preserved. Verified by developer-supplied Maven output, not independently executed by the assistant. No dedicated test class for the enum, which contains no custom behavior. No coverage percentage claimed.
