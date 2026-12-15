package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.random.SourceOfRandomness;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Measures what the sample generators produce, on 1,000 values (Phase 3.1). The numbers it
 * prints are recorded in REPORT.md, before and after improving the generators.
 */
class GeneratorMeasurementTest {

    private static final int COUNT = 1000;

    @Test
    void measureCellGenerator() {
        CellGenerator generator = new CellGenerator();
        SourceOfRandomness random = new SourceOfRandomness(new Random(1));
        int empty = 0;
        int small = 0;      // 2..16
        int medium = 0;     // 32..1024
        int at2048 = 0;
        int larger = 0;     // >= 4096
        int maxSeen = 0;
        TreeSet<Integer> distinct = new TreeSet<>();
        for (int i = 0; i < COUNT; i++) {
            Cell cell = generator.generate(random, null);
            assertTrue(cell.repOK());
            int value = cell.getValue();
            distinct.add(value);
            maxSeen = Math.max(maxSeen, value);
            if (value == 0) {
                empty++;
            } else if (value <= 16) {
                small++;
            } else if (value <= 1024) {
                medium++;
            } else if (value == 2048) {
                at2048++;
            } else {
                larger++;
            }
        }
        System.out.printf(
                "CELL empty=%d 2..16=%d 32..1024=%d 2048=%d >=4096=%d largest=%d distinct=%d values=%s%n",
                empty, small, medium, at2048, larger, maxSeen, distinct.size(), distinct);
        assertEquals(COUNT, empty + small + medium + at2048 + larger);
    }

    @Test
    void measureGridGenerator() {
        GridGenerator generator = new GridGenerator();
        SourceOfRandomness random = new SourceOfRandomness(new Random(1));
        Map<Integer, Integer> sizes = new TreeMap<>();
        int full = 0;
        int equalNeighbours = 0;
        int losing = 0;
        int winning = 0;
        int atLeast1024 = 0;
        int adjacent1024 = 0;
        int emptyGrids = 0;
        int maxSeen = 0;
        long nonEmptyCells = 0;
        int nonSquareOrInvalid = 0;
        for (int i = 0; i < COUNT; i++) {
            Grid grid = generator.generate(random, null);
            int[][] cells = grid.cells();
            sizes.merge(grid.size(), 1, Integer::sum);
            int n = grid.size();
            int nonEmpty = 0;
            boolean hasEqual = false;
            boolean hasAdjacent1024 = false;
            int localMax = 0;
            for (int r = 0; r < n; r++) {
                if (cells[r].length != n) {
                    nonSquareOrInvalid++;
                }
                for (int c = 0; c < n; c++) {
                    int v = cells[r][c];
                    if (v != 0) {
                        nonEmpty++;
                        assertTrue(v >= 2 && (v & (v - 1)) == 0, "invalid cell " + v);
                    }
                    localMax = Math.max(localMax, v);
                    if (v != 0 && c + 1 < n && cells[r][c + 1] == v) {
                        hasEqual = true;
                        if (v == 1024) {
                            hasAdjacent1024 = true;
                        }
                    }
                    if (v != 0 && r + 1 < n && cells[r + 1][c] == v) {
                        hasEqual = true;
                        if (v == 1024) {
                            hasAdjacent1024 = true;
                        }
                    }
                }
            }
            nonEmptyCells += nonEmpty;
            maxSeen = Math.max(maxSeen, localMax);
            boolean isFull = nonEmpty == n * n;
            if (isFull) {
                full++;
            }
            if (nonEmpty == 0) {
                emptyGrids++;
            }
            if (hasEqual) {
                equalNeighbours++;
            }
            if (hasAdjacent1024) {
                adjacent1024++;
            }
            if (localMax >= 1024) {
                atLeast1024++;
            }
            if (localMax >= Board.WINNING_VALUE) {
                winning++;
            }
            if (isFull && !hasEqual) {
                losing++;
            }
        }
        System.out.printf(
                "GRID sizes=%s full=%d equalNeighbours=%d losing=%d winning=%d >=1024=%d "
                        + "adjacent1024=%d empty=%d largest=%d meanNonEmpty=%.1f invalid=%d%n",
                sizes, full, equalNeighbours, losing, winning, atLeast1024,
                adjacent1024, emptyGrids, maxSeen, nonEmptyCells / (double) COUNT, nonSquareOrInvalid);
        assertEquals(COUNT, sizes.values().stream().mapToInt(Integer::intValue).sum());
    }
}
