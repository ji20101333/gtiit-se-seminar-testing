# Lab 2 report: Property-Based Testing and Random Test Generation

Team members:

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | 1804 | 0 | 795 | 0 — the stub `repOK()` returns `true`, so Randoop cannot see invariant violations yet |
| `randoop-v2` | yes | 1555 | 79 | 671 | 3 (copy constructor, `moveRight`, `setCell`) |
| After the fixes (`lab2-final`) | yes | | | | |

In `randoop-v1`, the 795 regression tests are 20,439 lines in total: 5 to 162 lines per test, 18 lines for the median test, 23.7 on average. They record return values and object state with `assertTrue` (5,019 times), `assertEquals` (791), `assertNotNull` (165) and `fail` (214), and the expected exceptions described below. There is no `ErrorTest` file: without a real `repOK()`, no generated sequence violated a contract that Randoop checks (equality, hash code, `toString`, unexpected exceptions).

Exceptions that Randoop recorded as expected in `randoop-v1`, and whether the specification really allows them:

| Exception | Method | Expected, according to the specification? |
|---|---|---|
| `IllegalArgumentException` | `Cell(int)` for a value that is not 0 or a power of two >= 2 (18 tests) | Yes: the constructor documents it. |
| `IllegalArgumentException` | `Cell.mergeWith` on empty or unequal cells (46 tests) | Yes: it documents the exception. |
| `IllegalArgumentException` | `Board(int, long)` with a size <= 0 (16 tests) | Yes: the constructor documents it. |
| `IllegalArgumentException`, message `bound must be positive` | `Board(int, long)` with size 1 (8 tests) and `Board.addRandomTile()` when exactly one cell is empty (1 test) | **No.** A 1 x 1 board "holds only one tile" and `addRandomTile()` must add a tile while a cell is empty. The exception comes from `nextInt(empty.size() - 1)`, which is `nextInt(0)` when one cell is empty. |
| `IndexOutOfBoundsException` | `Board.getCell` and `Board.setCell` for a position outside the board (81 tests) | Yes: both methods document it. |
| `NullPointerException` | `Cell.canMergeWith(null)`, `Cell.mergeWith(null)` and `new Board((Board) null)` (9 tests) | Yes: all three document it. |
| `ClassCastException` | `Board.equals(Object)` when the argument is not a `Board` (35 tests) | **No.** `equals` must return `false` for an object of another class; it must not throw. The cast `(Board) o` happens before any type test. |

In `randoop-v2`, with `repOK()` implemented, Randoop generated 79 error tests (1,555 sequences, 671 regression tests). Every error test is a failing `repOK()` assertion. Reduced to the operation that breaks the invariant, the 79 tests fall into three groups:

- **34 tests — copy constructor.** A board built with `new Board(other)` fails `repOK()`: `maxValue` is not copied, so the copy reports 0 even though `grid` has tiles. (The copy shares `size`, `score`, `emptyCount` and `grid`, but not `maxValue`.)
- **41 tests — `moveRight()`.** A board after `moveRight()` fails `repOK()`: a merge that produces a new largest tile updates `score` and `emptyCount` but not `maxValue`. For example, `new Board(2, 10)` followed by `moveRight()` leaves `maxValue` stale.
- **4 tests — `setCell()`.** A board after `setCell` fails `repOK()`: replacing a non-empty cell with `Cell.EMPTY` does not increase `emptyCount` (and replacing the largest tile does not lower `maxValue`); `setCell` only raises `maxValue` with `Math.max`.

## 2. Representation invariants

The invariant of `Board`, one clause per line, with the reason each clause must hold:

- `size > 0` — every constructor rejects a non-positive size, so a board always has at least one cell.
- `grid != null`, `grid.length == size`, every `grid[r] != null` and `grid[r].length == size` — the board is a `size x size` square; the constructors allocate it that way and the copy constructor clones each row.
- every cell in `grid` is non-null and satisfies `Cell.repOK()` — cells are initialised to `Cell.EMPTY`, `Cell`'s constructor only accepts a valid value, and `setCell` rejects `null`.
- `random != null` — the constructors pass it to `Objects.requireNonNull`, and the copy constructor copies it from a valid board.
- `score >= 0` and `score % 4 == 0` — the score starts at 0 and only increases, by the value of each merged tile; a merged tile is twice a non-empty cell value (at least 2), hence a power of two of at least 4.
- `emptyCount` equals the number of empty cells in `grid` — the field documentation promises it, and `hasEmptyCells()` and `isFull()` read it instead of scanning the grid.
- `maxValue` equals the largest cell value in `grid`, or 0 when every cell is empty — the field documentation promises it, and `getMaxValue()` and `isWinningBoard()` read it instead of scanning the grid.

`Cell.repOK()` checks that `value == 0`, or `value >= 2` and `value` has exactly one set bit (a power of two). `Board.repOK()` checks all the clauses above without changing the board and returns `false` instead of throwing on null fields.

## 3. Generators

What the generators produce, measured on 1,000 values with `new Random(1)` by
`GeneratorMeasurementTest` (add the categories you counted):

| Generator | Version | Sizes | Full grids | Grids with two equal neighbours | Largest tile seen | Winning grids | Losing grids | Adjacent 1024 pair | Empty grids | Mean non-empty cells |
|---|---|---|---|---|---|---|---|---|---|---|
| `GridGenerator` | sample | 4 only (1000) | 33 | 976 | 16 | 0 | 0 | 0 | 0 | 12.8 |
| `GridGenerator` | yours | 1..10: 1→28, 2→32, 3→36, 4→695, 5→50, 6→53, 7→33, 8→18, 9→24, 10→31 | 484 | 737 | 1,073,741,824 (2<sup>30</sup>) | 439 | 139 | 131 | 7 | 19.5 |

| Generator | Version | Empty cells | 2..16 | 32..1024 | 2048 | >= 4096 | Largest tile seen | Distinct values |
|---|---|---|---|---|---|---|---|---|
| `CellGenerator` | sample | 191 | 280 | 443 | 86 | 0 | 2048 | 12 |
| `CellGenerator` | yours | 92 | 335 | 139 | 122 | 312 | 1,073,741,824 (2<sup>30</sup>) | 31 |

**Which inputs the sample generators could never produce, and what was rare.** The sample
`GridGenerator` only generated 4 x 4 boards with values in {0, 2, 4, 8, 16}. It could never
produce another size, any tile of 32 or more (so never a 1024 pair, a winning board or the
`MAX_VALUE` edge), a losing board, or an empty board. Full boards were rare (3.3%), while
two equal neighbours were almost always present (97.6%), so merges were frequent but only of
small tiles. The sample `CellGenerator` could never produce 4096 or any larger power of two:
it only reached 2<sup>11</sup> = 2048, so it missed 19 of the 30 valid exponents.

**How the generators were improved.** `CellGenerator` now mixes (10%) the empty cell, (30%)
the small tiles 2, 4, 8, 16, (30%) a uniform choice of every exponent 1..30, (10%) 1024,
(10%) 2048 and (10%) `MAX_VALUE`. It can therefore produce all 31 valid values (0 and
2<sup>1</sup>..2<sup>30</sup>). `GridGenerator` stacks `CellGenerator` and chooses a size
(mainly 4 x 4, but every size 1..10 is reachable) and a mode: 30% any valid value, 20%
uniform small values {0, 2, 4, 8, 16, 32}, 10% sparse, 10% full, 10% winning, 10% losing
(a full 2/4 checkerboard) and 10% with a horizontally adjacent pair of 1024 or 2048 tiles.
The measurements after the change show that the interesting situations now come up often:
48.4% full grids, 43.9% winning grids, 13.9% losing grids and 13.1% grids with an adjacent
1024 pair, while 0.7% are completely empty and every size 1..10 appears.

**Shrinking.** `GridGenerator.doShrink` offers, in order: a smaller square (drop the last
row and column), an empty grid of the same size, a copy with one non-empty cell set to 0
(up to six candidates), and a copy with every tile of at least 4 halved. `CellGenerator`
also has `doShrink`, offering the empty cell and every smaller power of two. This turned
failures into tiny counterexamples, for example `[[2]]` for `setCell`, a 3 x 3 grid with a
vertical pair of `MAX_VALUE` tiles for the up/down mirror property, and
`{ {0, 0}, {2, 2} }` for the score/maxValue properties.

**Extra generator.** `BoundaryIntGenerator` produces boundary ints for the constructor
property of `Cell` (`Integer.MIN_VALUE`, `Integer.MAX_VALUE`, negatives, 0, 1, small
numbers, non-powers of two and powers of two up to 2<sup>30</sup>). The built-in int
generator almost never produces `Integer.MIN_VALUE`, which is the value that exposes the
`Cell(int)` bug.

## 4. Properties

| Class | Property | Kind (invariant, postcondition, metamorphic, consistency, sequences, ...) | Bugs it revealed |
|---|---|---|---|
| `CellProperties` | `everyPowerOfTwoFromTwoUpIsAValidTile` | postcondition | none |
| `CellProperties` | `canMergeWithIsSymmetric` | consistency | none |
| `CellProperties` | `everyGeneratedCellSatisfiesTheInvariant` | invariant | none |
| `CellProperties` | `canMergeWithMatchesTheSpecification` | consistency | none |
| `CellProperties` | `mergeWithDoublesTheValueAndLeavesBothCellsUnchanged` | postcondition | none |
| `CellProperties` | `mergeWithRejectsCellsThatCannotMerge` | postcondition | none |
| `CellProperties` | `constructorAcceptsExactlyZeroAndPowersOfTwoAtLeastTwo` | postcondition | `Cell(int)` accepts `Integer.MIN_VALUE` |
| `CellProperties` | `mergeWithRejectsAValueAboveMaxValue` | postcondition | none |
| `CellProperties` | `mergeWithNullThrowsNullPointerException` | postcondition | none |
| `CellProperties` | `equalsIsConsistentWithHashCodeAndRejectsOtherTypes` | consistency | none |
| `CellProperties` | `toStringRepresentsTheCell` | postcondition | none |
| `BoardProperties` | `movesKeepTheSumOfTheTiles` | metamorphic | `moveRight` does not update `maxValue`; moves throw when two `MAX_VALUE` tiles merge |
| `BoardProperties` | `moveReturnsTrueExactlyWhenTheBoardChanges` | postcondition | moves throw when two `MAX_VALUE` tiles merge; `moveRight` leaves `maxValue` stale |
| `BoardProperties` | `scoreNeverDecreasesAndStaysAMultipleOfFour` | postcondition | `moveRight` leaves `maxValue` stale (fails `repOK`) |
| `BoardProperties` | `movingLeftIsTheMirrorOfMovingRight` | metamorphic | `moveRight` leaves `maxValue` stale; `moveLeft` refuses to merge 1024 tiles |
| `BoardProperties` | `movingUpIsTheMirrorOfMovingDown` | metamorphic | moves throw when two `MAX_VALUE` tiles merge |
| `BoardProperties` | `queriesAgreeWithTheGrid` | consistency | `moveRight` leaves `maxValue` stale (`getMaxValue`) |
| `BoardProperties` | `copyConstructorCopiesTheBoard` | consistency | copy constructor does not copy `maxValue` |
| `BoardProperties` | `setCellReplacesTheCellAndKeepsTheBoardValid` | postcondition | `setCell` does not update `emptyCount` / `maxValue` |
| `BoardProperties` | `equalsIsReflexiveSymmetricAndRejectsOtherTypes` | consistency | `equals` throws `ClassCastException` for another type |
| `BoardProperties` | `addRandomTileAddsExactlyOneTileInAnEmptyCell` | postcondition | `addRandomTile` throws `IllegalArgumentException` with one empty cell |
| `BoardProperties` | `addRandomTileFillsTheBoard` | sequences | `addRandomTile` throws `IllegalArgumentException` with one empty cell |
| `BoardProperties` | `movesAndRandomTilesKeepTheRepresentationInvariant` | invariant, sequences | `moveRight` leaves `maxValue` stale (`repOK` fails after RIGHT) |

One property was wrong when first written: `scoreGrowsByTheIncreaseInTheTileSum` assumed
that a merge raises the sum of the tiles by the merged value. It does not: two equal tiles
`v, v` sum to `2v`, exactly the value of the merged tile, so a move keeps the sum of the
tiles unchanged (which is the sample property `movesKeepTheSumOfTheTiles`). The property was
replaced by `scoreNeverDecreasesAndStaysAMultipleOfFour`.

## 5. Bugs found

| Issue | Summary | Class and method | Found by (Randoop, property, unit test) | Regression test |
|---|---|---|---|---|
| #1 | | | | |

## 6. Which technique found which bug

Mark each cell with "yes", "no", or "only after ..." (for instance, "only after improving the generator").

| Bug (issue) | Your Lab 1 tests | Randoop without repOK | Randoop with repOK | Your properties |
|---|---|---|---|---|
| #1 | | | | |

## 7. Regression (Phase 5)

How many of the regression tests generated in `randoop-v2` failed on your fixed code? Group the failures by
cause, and say for each group whether it is a regression or a frozen bug.

| Cause | Failing tests | Regression or frozen bug? |
|---|---|---|
| | | |

## 8. Reflection

Answer briefly.

1. Which bugs did Randoop find without `repOK()`? Which ones only with it? Why could the others escape it?
2. Which bugs did only your properties find? What did the property, or the generator, need for that?
3. Did a generator change make a property fail that had passed before? What did your measurements show?
4. Did one of your properties turn out to be wrong? How did you notice?
5. Which technique would you use first on similar code, and why?
