package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Generator of grids (board descriptions, see {@link Grid}).
 *
 * <p>The sample generator produced only 4 x 4 grids whose cells were 0, 2, 4, 8 or 16. This
 * generator can produce every size from 1 to 10, and every valid cell value (0 and every
 * power of two up to {@link Cell#MAX_VALUE}), and it aims at the situations that make a
 * property fail: full boards, winning boards, losing boards, sparse boards and boards with a
 * mergeable pair of 1024 or 2048 tiles.
 *
 * <p>It stacks {@link CellGenerator} for the individual cell values, and keeps a uniform
 * branch so that unexpected boards still appear. {@link #doShrink} turns a failing grid into
 * a smaller one: fewer rows and columns, empty cells, or smaller values.
 */
public class GridGenerator extends Generator<Grid> {

    private static final int[] SMALL_VALUES = {0, 2, 4, 8, 16, 32};
    private static final int[] TILE_VALUES = {2, 4, 8, 16, 32};
    private static final int[] WINNING_VALUES = {2048, 4096, 8192, Cell.MAX_VALUE};

    private final CellGenerator cellGenerator = new CellGenerator();

    public GridGenerator() {
        super(Grid.class);
    }

    @Override
    public Grid generate(SourceOfRandomness random, GenerationStatus status) {
        int size = chooseSize(random);
        int mode = random.nextInt(0, 9);
        int[][] cells;
        if (mode <= 2) {
            // 30%: every valid value, mostly dense boards
            cells = new int[size][size];
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    cells[r][c] = cellGenerator.generate(random, status).getValue();
                }
            }
        } else if (mode <= 4) {
            // 20%: small values only, so that merges are common
            cells = new int[size][size];
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    cells[r][c] = SMALL_VALUES[random.nextInt(0, SMALL_VALUES.length - 1)];
                }
            }
        } else if (mode == 5) {
            // 10%: a sparse board (occasionally completely empty)
            cells = new int[size][size];
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (random.nextInt(0, 9) < 2) {
                        cells[r][c] = TILE_VALUES[random.nextInt(0, TILE_VALUES.length - 1)];
                    }
                }
            }
        } else if (mode == 6) {
            // 10%: a full board
            cells = fullBoard(random, size);
        } else if (mode == 7) {
            // 10%: a winning board
            cells = fullBoard(random, size);
            int r = random.nextInt(0, size - 1);
            int c = random.nextInt(0, size - 1);
            cells[r][c] = WINNING_VALUES[random.nextInt(0, WINNING_VALUES.length - 1)];
        } else if (mode == 8) {
            // 10%: a losing board: full, with no two equal adjacent cells
            cells = new int[size][size];
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    cells[r][c] = (r + c) % 2 == 0 ? 2 : 4;
                }
            }
        } else {
            // 10%: a near-winning board with a horizontally mergeable pair of 1024/2048
            cells = fullBoard(random, size);
            int value = 1 << random.nextInt(10, 11);
            if (size == 1) {
                cells[0][0] = value;
            } else {
                int r = random.nextInt(0, size - 1);
                int c = random.nextInt(0, size - 2);
                cells[r][c] = value;
                cells[r][c + 1] = value;
            }
        }
        return new Grid(cells, random.nextLong());
    }

    /** Chooses a board size: mostly 4 x 4, with every size from 1 to 10 possible. */
    private int chooseSize(SourceOfRandomness random) {
        int kind = random.nextInt(0, 9);
        if (kind < 7) {
            return 4;
        }
        if (kind == 7) {
            return random.nextInt(1, 3);
        }
        if (kind == 8) {
            return random.nextInt(5, 6);
        }
        return random.nextInt(7, 10);
    }

    /** A full board of small tiles. */
    private int[][] fullBoard(SourceOfRandomness random, int size) {
        int[][] cells = new int[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                cells[r][c] = TILE_VALUES[random.nextInt(0, TILE_VALUES.length - 1)];
            }
        }
        return cells;
    }

    @Override
    public List<Grid> doShrink(SourceOfRandomness random, Grid larger) {
        List<Grid> shrinks = new ArrayList<>();
        int[][] cells = larger.cells();
        int size = larger.size();
        long seed = larger.seed();

        // Try the smaller square first: failures on edges usually survive it.
        if (size > 1) {
            int[][] smaller = new int[size - 1][size - 1];
            for (int r = 0; r < size - 1; r++) {
                System.arraycopy(cells[r], 0, smaller[r], 0, size - 1);
            }
            shrinks.add(new Grid(smaller, seed));
        }

        // An empty board of the same size.
        int[][] empty = new int[size][size];
        if (!Arrays.deepEquals(empty, cells)) {
            shrinks.add(new Grid(empty, seed));
        }

        // Zero one non-empty cell at a time.
        int zeroed = 0;
        for (int r = 0; r < size && zeroed < 6; r++) {
            for (int c = 0; c < size && zeroed < 6; c++) {
                if (cells[r][c] != 0) {
                    int[][] copy = copy(cells);
                    copy[r][c] = 0;
                    shrinks.add(new Grid(copy, seed));
                    zeroed++;
                }
            }
        }

        // Halve every tile of at least 4 (2 cannot be halved and stay valid).
        int[][] halved = new int[size][size];
        boolean changed = false;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int value = cells[r][c];
                halved[r][c] = value >= 4 ? value / 2 : value;
                changed |= halved[r][c] != value;
            }
        }
        if (changed) {
            shrinks.add(new Grid(halved, seed));
        }
        return shrinks;
    }

    private static int[][] copy(int[][] cells) {
        int[][] copy = new int[cells.length][];
        for (int r = 0; r < cells.length; r++) {
            copy[r] = cells[r].clone();
        }
        return copy;
    }
}
