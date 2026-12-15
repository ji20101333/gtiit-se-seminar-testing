# Lab 2 report: Property-Based Testing and Random Test Generation

Team members:

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | 1804 | 0 | 795 | 0 — the stub `repOK()` returns `true`, so Randoop cannot see invariant violations yet |
| `randoop-v2` | yes | | | | |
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

## 2. Representation invariants

The invariant of `Board`, one clause per line, with the reason each clause must hold:

-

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
