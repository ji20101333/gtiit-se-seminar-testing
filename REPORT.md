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

What the generators produce, measured on 1,000 values (add the categories you counted):

| Generator | Version | Sizes | Full grids | Grids with two equal neighbours | Largest tile seen | ... |
|---|---|---|---|---|---|---|
| `GridGenerator` | sample | | | | | |
| `GridGenerator` | yours | | | | | |
| `CellGenerator` | sample | n/a | n/a | n/a | | |
| `CellGenerator` | yours | n/a | n/a | n/a | | |

## 4. Properties

| Class | Property | Kind (invariant, postcondition, metamorphic, consistency, sequences, ...) | Bugs it revealed |
|---|---|---|---|
| | | | |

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
