package cn.edu.gtiit.game2048;

import cn.edu.gtiit.game2048.Board.Direction;
import com.pholser.junit.quickcheck.From;
import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.generator.InRange;
import com.pholser.junit.quickcheck.generator.Size;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static cn.edu.gtiit.game2048.Boards.emptyCount;
import static cn.edu.gtiit.game2048.Boards.isLosing;
import static cn.edu.gtiit.game2048.Boards.max;
import static cn.edu.gtiit.game2048.Boards.mirrorHorizontally;
import static cn.edu.gtiit.game2048.Boards.mirrorVertically;
import static cn.edu.gtiit.game2048.Boards.sum;
import static cn.edu.gtiit.game2048.Boards.values;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.junit.Assume.assumeTrue;

/**
 * Properties of {@link Board}. Properties receive a {@link Grid}, not a board, and build a
 * new board from it with {@link Grid#toBoard()}. A property may then change its board
 * freely: the generated grid stays as it was, which junit-quickcheck needs in order to
 * shrink it.
 */
@RunWith(JUnitQuickcheck.class)
public class BoardProperties {

    // ======================= METAMORPHIC AND POSTCONDITIONS =======================

    /** Metamorphic: a move only slides and merges tiles, so it keeps the sum of the tiles. */
    @Property
    public void movesKeepTheSumOfTheTiles(@From(GridGenerator.class) Grid grid, Direction direction) {
        Board board = grid.toBoard();
        moveOrFail(board, direction);
        assertEquals(sum(grid.cells()), sum(values(board)));
        assertTrue(board.repOK());
    }

    /** Postcondition: a move returns true if and only if it changed the board. */
    @Property
    public void moveReturnsTrueExactlyWhenTheBoardChanges(
            @From(GridGenerator.class) Grid grid, Direction direction) {
        Board board = grid.toBoard();
        int[][] before = values(board);
        int score = board.getScore();

        boolean changed = moveOrFail(board, direction);

        boolean differs = !Arrays.deepEquals(before, values(board)) || score != board.getScore();
        assertEquals("move " + direction + " returned " + changed, differs, changed);
        assertTrue(board.repOK());
    }

    /** Postcondition: a move never lowers the score, and the score is always a multiple of 4. */
    @Property
    public void scoreNeverDecreasesAndStaysAMultipleOfFour(
            @From(GridGenerator.class) Grid grid, Direction direction) {
        Board board = grid.toBoard();
        int scoreBefore = board.getScore();

        moveOrFail(board, direction);

        assertTrue("the score decreased from " + scoreBefore + " to " + board.getScore(),
                board.getScore() >= scoreBefore);
        assertEquals(0, board.getScore() % 4);
        assertTrue(board.repOK());
    }

    /** Moves the board, turning an unexpected exception into a shrinkable failure. */
    private static boolean moveOrFail(Board board, Direction direction) {
        try {
            return board.move(direction);
        } catch (RuntimeException e) {
            fail("move(" + direction + ") threw " + e);
            return false;
        }
    }

    /** Metamorphic: moving left is to moving right as the board is to its horizontal mirror. */
    @Property
    public void movingLeftIsTheMirrorOfMovingRight(@From(GridGenerator.class) Grid grid) {
        int[][] cells = grid.cells();
        Board left = Board.of(cells, new Random(grid.seed()));
        Board right = Board.of(mirrorHorizontally(cells), new Random(grid.seed()));

        moveOrFail(left, Direction.LEFT);
        moveOrFail(right, Direction.RIGHT);

        int[][] expected = values(left);
        int[][] actual = mirrorHorizontally(values(right));
        assertTrue("moveLeft gave " + Arrays.deepToString(expected)
                        + " but mirroring moveRight gave " + Arrays.deepToString(actual),
                Arrays.deepEquals(expected, actual));
        assertEquals(left.getScore(), right.getScore());
        assertTrue(left.repOK());
        assertTrue(right.repOK());
    }

    /** Metamorphic: moving up is to moving down as the board is to its vertical mirror. */
    @Property
    public void movingUpIsTheMirrorOfMovingDown(@From(GridGenerator.class) Grid grid) {
        int[][] cells = grid.cells();
        Board up = Board.of(cells, new Random(grid.seed()));
        Board down = Board.of(mirrorVertically(cells), new Random(grid.seed()));

        moveOrFail(up, Direction.UP);
        moveOrFail(down, Direction.DOWN);

        int[][] expected = values(up);
        int[][] actual = mirrorVertically(values(down));
        assertTrue("moveUp gave " + Arrays.deepToString(expected)
                        + " but mirroring moveDown gave " + Arrays.deepToString(actual),
                Arrays.deepEquals(expected, actual));
        assertEquals(up.getScore(), down.getScore());
        assertTrue(up.repOK());
        assertTrue(down.repOK());
    }

    // ======================= CONSISTENCY BETWEEN OPERATIONS =======================

    /**
     * Consistency: the queries that read the derived values agree with a scan of the grid
     * after a move.
     */
    @Property
    public void queriesAgreeWithTheGrid(@From(GridGenerator.class) Grid grid, Direction direction) {
        Board board = grid.toBoard();
        moveOrFail(board, direction);
        int[][] cells = values(board);
        int empty = emptyCount(cells);

        assertEquals(empty > 0, board.hasEmptyCells());
        assertEquals(empty == 0, board.isFull());
        assertEquals(empty, board.getEmptyPositions().size());
        assertEquals(max(cells), board.getMaxValue());
        assertEquals(max(cells) >= Board.WINNING_VALUE, board.isWinningBoard());
        assertEquals(isLosing(cells), board.isLosingBoard());
        assertTrue(board.repOK());
    }

    /** Consistency: the copy constructor copies everything, including the derived values. */
    @Property
    public void copyConstructorCopiesTheBoard(@From(GridGenerator.class) Grid grid) {
        Board original = grid.toBoard();

        Board copy = new Board(original);

        assertEquals(original.getSize(), copy.getSize());
        assertEquals(original.getScore(), copy.getScore());
        assertEquals(original.getMaxValue(), copy.getMaxValue());
        assertTrue(Arrays.deepEquals(values(original), values(copy)));
        assertEquals(original, copy);
        assertEquals(original.hashCode(), copy.hashCode());
        assertTrue(copy.repOK());
    }

    /** Postcondition: setCell replaces the cell, keeps the score and keeps the board valid. */
    @Property
    public void setCellReplacesTheCellAndKeepsTheBoardValid(
            @From(GridGenerator.class) Grid grid,
            @InRange(minInt = 0, maxInt = 1000) int rowIndex,
            @InRange(minInt = 0, maxInt = 1000) int colIndex,
            @From(CellGenerator.class) Cell cell) {
        Board board = grid.toBoard();
        int row = Math.floorMod(rowIndex, board.getSize());
        int col = Math.floorMod(colIndex, board.getSize());
        int score = board.getScore();

        board.setCell(row, col, cell);

        assertSame(cell, board.getCell(row, col));
        assertEquals(score, board.getScore());
        assertTrue("repOK failed after setCell(" + row + ", " + col + ", " + cell + ")",
                board.repOK());
    }

    /** Consistency: equals is reflexive and symmetric, and rejects objects of other types. */
    @Property
    public void equalsIsReflexiveSymmetricAndRejectsOtherTypes(@From(GridGenerator.class) Grid grid) {
        Board first = grid.toBoard();
        Board second = grid.toBoard();

        assertTrue(first.equals(first));
        assertTrue(first.equals(second));
        assertTrue(second.equals(first));
        assertEquals(first.hashCode(), second.hashCode());
        assertFalse(first.equals(null));
        try {
            assertFalse("a board must not equal a String", first.equals("not a board"));
        } catch (ClassCastException e) {
            fail("equals threw ClassCastException for a String; it must return false");
        }
        try {
            assertFalse("a board must not equal a plain Object", first.equals(new Object()));
        } catch (ClassCastException e) {
            fail("equals threw ClassCastException for an Object; it must return false");
        }
    }

    // ======================= addRandomTile =======================

    /** Postcondition: addRandomTile adds exactly one 2 or 4 in an empty cell. */
    @Property
    public void addRandomTileAddsExactlyOneTileInAnEmptyCell(@From(GridGenerator.class) Grid grid) {
        Board board = grid.toBoard();
        assumeTrue(board.hasEmptyCells());
        Set<Board.Position> emptyBefore = board.getEmptyPositions();
        int[][] before = values(board);
        int score = board.getScore();

        try {
            assertTrue(board.addRandomTile());
        } catch (RuntimeException e) {
            fail("addRandomTile threw " + e + " with " + emptyBefore.size() + " empty cells");
            return;
        }

        assertEquals(score, board.getScore());
        Set<Board.Position> emptyAfter = board.getEmptyPositions();
        assertEquals(emptyBefore.size() - 1, emptyAfter.size());
        Set<Board.Position> newPositions = new HashSet<>(emptyBefore);
        newPositions.removeAll(emptyAfter);
        assertEquals(1, newPositions.size());
        Board.Position position = newPositions.iterator().next();
        int value = board.getCell(position.row(), position.col()).getValue();
        assertTrue("the new tile must be 2 or 4, was " + value, value == 2 || value == 4);
        int[][] after = values(board);
        for (int r = 0; r < board.getSize(); r++) {
            for (int c = 0; c < board.getSize(); c++) {
                if (r != position.row() || c != position.col()) {
                    assertEquals(before[r][c], after[r][c]);
                }
            }
        }
        assertTrue(board.repOK());
    }

    /**
     * Postcondition: repeated calls fill the board and then return false. This is a
     * sequence property: every step must leave room for the next tile.
     */
    @Property
    public void addRandomTileFillsTheBoard(@From(GridGenerator.class) Grid grid) {
        int size = grid.size();
        Board board = Board.of(new int[size][size], new Random(grid.seed()));
        while (board.hasEmptyCells()) {
            int empty = board.getEmptyPositions().size();
            try {
                assertTrue(board.addRandomTile());
            } catch (RuntimeException e) {
                fail("addRandomTile threw " + e + " with " + empty + " empty cells left");
                return;
            }
            assertTrue(board.repOK());
        }
        assertTrue(board.isFull());
        assertFalse(board.addRandomTile());
        assertTrue(board.repOK());
    }

    // ======================= SEQUENCES OF OPERATIONS =======================

    /**
     * Invariant over a sequence: after every move, and after every tile added for a move
     * that changed the board, the representation invariant still holds.
     */
    @Property(trials = 100)
    public void movesAndRandomTilesKeepTheRepresentationInvariant(
            @From(GridGenerator.class) Grid grid,
            @Size(max = 20) List<Direction> directions) {
        Board board = grid.toBoard();
        for (Direction direction : directions) {
            boolean changed = moveOrFail(board, direction);
            assertTrue("repOK failed after moving " + direction + " on " + grid, board.repOK());
            if (changed) {
                try {
                    board.addRandomTile();
                } catch (RuntimeException e) {
                    fail("addRandomTile threw " + e + " after moving " + direction);
                    return;
                }
                assertTrue("repOK failed after addRandomTile", board.repOK());
            }
        }
    }
}
