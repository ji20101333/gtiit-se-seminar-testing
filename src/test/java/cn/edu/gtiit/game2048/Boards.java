package cn.edu.gtiit.game2048;

/**
 * Helper functions on boards, for tests and properties. Add your own helpers here.
 */
final class Boards {

    private Boards() {
    }

    /** The values of all cells of a board, row by row (0 for an empty cell). */
    static int[][] values(Board board) {
        int n = board.getSize();
        int[][] values = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = board.getCell(r, c).getValue();
            }
        }
        return values;
    }

    /** The sum of all values. */
    static long sum(int[][] values) {
        long sum = 0;
        for (int[] row : values) {
            for (int v : row) {
                sum += v;
            }
        }
        return sum;
    }

    /** The largest value, or 0 if every cell is empty. */
    static int max(int[][] values) {
        int max = 0;
        for (int[] row : values) {
            for (int v : row) {
                max = Math.max(max, v);
            }
        }
        return max;
    }

    /** The number of empty (0) cells. */
    static int emptyCount(int[][] values) {
        int empty = 0;
        for (int[] row : values) {
            for (int v : row) {
                if (v == 0) {
                    empty++;
                }
            }
        }
        return empty;
    }

    /**
     * Whether two non-empty adjacent cells (horizontally or vertically) have the same value,
     * so that some move could merge them.
     */
    static boolean hasMergeableNeighbours(int[][] values) {
        int n = values.length;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int value = values[r][c];
                if (value == 0) {
                    continue;
                }
                if (c + 1 < n && values[r][c + 1] == value) {
                    return true;
                }
                if (r + 1 < n && values[r + 1][c] == value) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Whether the board is losing: full, with no mergeable neighbours. */
    static boolean isLosing(int[][] values) {
        return emptyCount(values) == 0 && !hasMergeableNeighbours(values);
    }

    /** Mirrors a matrix left-to-right. */
    static int[][] mirrorHorizontally(int[][] values) {
        int n = values.length;
        int[][] mirrored = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                mirrored[r][c] = values[r][n - 1 - c];
            }
        }
        return mirrored;
    }

    /** Mirrors a matrix top-to-bottom. */
    static int[][] mirrorVertically(int[][] values) {
        int n = values.length;
        int[][] mirrored = new int[n][n];
        for (int r = 0; r < n; r++) {
            System.arraycopy(values[n - 1 - r], 0, mirrored[r], 0, n);
        }
        return mirrored;
    }
}
