# Game rules and edge cases

**Status: provisional reconstruction, not an authenticated rulebook.** The planning conversation identified the game as Point Gomoku / Point Omok from *The Devil's Plan* season 3 (episode 13 was suggested). The values below reflect the earlier discussion, not independent verification during this documentation task. Before locking Classic rules or writing tests for disputed behavior, check the episode's original rules and reliable corroborating sources. Record the source, relevant segment or rule and any discrepancies here. Do not silently substitute rules from fan implementations.

## Intended Classic baseline

| Parameter | Working assumption |
| --- | --- |
| Board | 19 × 19 playable intersections, initially empty (verify starting layout) |
| Players | Two, Black and White |
| Initial budget | 10 points each |
| Regeneration | 10 points per new round |
| Carryover | 50% of unspent points, rounded down |
| Bid minimum | 1 point per selected position, integer bids |
| Auction positions | 3 consecutive empty positions on one straight line |
| Winning length | Exactly 5 consecutive own-color stones |
| Overlines | More than 5 consecutive stones do not count as a winning line |
| Auction tie | Non-selector wins tied position |
| Timer | 90 seconds selection and 90 seconds bidding; exact timing/timeout policy unverified |
| Information | Budgets and individual bids private; board, selection and ownership results public |

## Working round flow

1. Establish the current selector and private budgets. First-selector assignment requires verification.
2. The selector chooses the required number of consecutive empty positions along a horizontal, vertical or diagonal line. Order/orientation normalization must not change the mapping between positions and bids.
3. Each player submits an integer bid for every selected position. Each bid meets the minimum; the total cannot exceed that player's current budget. In secret bidding the choices remain hidden until resolved and are not revealed to the opponent afterward.
4. Resolve all positions independently: higher bid wins; a tie goes to the non-selector. Both players pay all their submitted bids, including losing bids (working assumption).
5. Place all awarded stones as one round result. Evaluate both players' winning lines after all placements, not after each intermediate stone.
6. If neither player wins and play can continue, regenerate budgets and alternate the selector.

Working formula for the next round, using integer arithmetic:

`nextBudget = regeneration + floor((previousBudget - totalBid) * carryoverPercent / 100)`

Example: with 10 available and 8 spent, the next budget is `10 + floor(2 × 50 / 100) = 11`.

### Winning lines

Count maximal, consecutive same-color runs in the four canonical directions: horizontal, vertical, diagonal down-right, diagonal down-left. A six-stone run must not be counted as two five-stone runs. Evaluate both players. The earlier discussion suggested the player with more winning lines wins when both complete a line in the same round; verify this and the equal-count outcome. A draw was suggested for equal counts, but is not a confirmed original rule.

## Custom mode

Confirmed editable settings: board size, initial budget, regeneration, carryover percentage, minimum bid, timer duration/policy, winning length, auction position count and secrecy. Reuse the same domain behavior where possible. Exact-length victory and auction tie-break are not currently configurable.

Custom timeout policies agreed: automatic confirmation (default), forfeiture, warning-only, and timer disabled. For automatic confirmation, use a valid draft bid; if none exists, a deterministic valid fallback must be defined. If no valid selection has been made, automatically select a valid group when one exists. The exact fallback algorithm and simultaneous timeouts remain design decisions. Handoff time should not consume either player's thinking time (proposed local UX behavior).

Custom visibility may expose opponent budgets and/or bids. Precise timing of public bid disclosure remains open; revealing a first player's bid before the second submits changes the strategic game. Recommended default: collect both bids before any configured public reveal. Confirm before implementation.

### Validation to design before Custom implementation

- Positive board size, winning length and auction length; required line lengths cannot exceed the board size. Define practical min/max limits before UI work.
- Non-negative integer point parameters and a carryover percentage within 0–100 (proposed range).
- Ensure the starting budget and regeneration policy can support the minimum total bid in every reachable playable round, or define the explicit alternative outcome. A simple sufficient constraint is each of initial budget and regeneration at least `auctionCount * minimumBid`.
- Guard arithmetic against overflow and invalid values, especially with larger custom budgets and carryover.
- Decide how to handle a full board or a board with no legal consecutive empty group. Do not allow an infinite or deadlocked round.

## Unresolved Classic questions — verify before affected code

| ID | Question |
| --- | --- |
| RULE-01 | Confirm edition, episode, board dimensions and starting layout. |
| RULE-02 | How are the starting colors and initial selector chosen? |
| RULE-03 | Are selections allowed in all four directions? Must all selected positions be consecutive and empty? |
| RULE-04 | Confirm minimum bid, budget secrecy, both-player payment, regeneration and rounding. |
| RULE-05 | Confirm tie-break, exact-length winning runs and simultaneous wins (including equal line counts). |
| RULE-06 | Confirm phase timers, invalid/missing submissions and the exact timeout penalty. |
| RULE-07 | What happens when no valid selection remains, or the board is full? |
| RULE-08 | Are there special opening restrictions, end conditions or other rules not captured here? |

These open items do not block implementing generic board coordinates and safe placement. They do block claiming a fully faithful Classic engine.

## Essential test scenarios (expand just in time)

| Area | Scenarios |
| --- | --- |
| Board | Empty initialization, corners/bounds, occupancy, no replacement, reject invalid/null inputs without mutation. |
| Selection | Correct count, no duplicates, same straight line, consecutive coordinates, empty cells, all four directions, edge of board. |
| Bids | Minimum, exact budget, above budget, negative bids, missing or extra entries, invalid phase, duplicate submission. |
| Auction | Both colors win different cells, equal bids, all positions tied, all wins for one player, both players charged, atomic placement. |
| Budget | Zero remainder, odd carryover rounding, minimum viable budget, custom settings and bounds. |
| Victory | Four/five/six, each direction, runs at edges, interrupted lines, overlapping distinct directions, both players win same round. |
| Flow | No next round after terminal result, selector alternates, reject invalid phase transitions, no legal selection, timeouts once defined. |
| Privacy | Hidden budget/bids absent from opponent-facing projections; no private data on handoff or public view. |

## Source log

No primary source was inspected for this documentation snapshot. Earlier conversation mentioned fan implementations and the show's subtitles, but their contents and citations have not been independently rechecked here. Candidate references to verify (URLs from the planning discussion, availability and rule fidelity unconfirmed): `https://www.puzzlthink.com/en/point-omok`, `https://onix.games/games/point-gomoku`, `https://devilstable.app/games/point-gomoku`, `https://point-gomoku.vercel.app/ko/rules`. Treat implementations as secondary evidence, not the original authority.
