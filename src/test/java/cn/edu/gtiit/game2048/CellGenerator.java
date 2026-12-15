package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;

import java.util.ArrayList;
import java.util.List;

/**
 * Generator of cells. It can produce every valid cell: the empty cell and every power of
 * two from 2 to {@link Cell#MAX_VALUE} (2<sup>30</sup>). It mixes a uniform choice over the
 * whole range with extra weight on the values that matter to the game (small tiles, 1024,
 * 2048 and the largest value).
 *
 * <p>When a property fails on a cell, {@link #doShrink} offers smaller cells, so that the
 * counterexample is as small as possible.
 */
public class CellGenerator extends Generator<Cell> {

    private static final int MAX_EXPONENT = 30;

    public CellGenerator() {
        super(Cell.class);
    }

    @Override
    public Cell generate(SourceOfRandomness random, GenerationStatus status) {
        int kind = random.nextInt(0, 9);
        if (kind == 0) {
            // 10%: the empty cell
            return Cell.EMPTY;
        }
        if (kind <= 3) {
            // 30%: the small tiles, which merge most often
            return new Cell(1 << random.nextInt(1, 4));
        }
        if (kind <= 6) {
            // 30%: any power of two in the valid range, uniformly
            return new Cell(1 << random.nextInt(1, MAX_EXPONENT));
        }
        if (kind == 7) {
            // 10%: the interesting edge just below the winning value
            return new Cell(1 << 10);
        }
        if (kind == 8) {
            // 10%: the winning value itself
            return new Cell(1 << 11);
        }
        // 10%: the largest value a cell can hold
        return new Cell(Cell.MAX_VALUE);
    }

    @Override
    public List<Cell> doShrink(SourceOfRandomness random, Cell larger) {
        List<Cell> shrinks = new ArrayList<>();
        int value = larger.getValue();
        if (value != 0) {
            shrinks.add(Cell.EMPTY);
            for (int smaller = 2; smaller < value; smaller <<= 1) {
                shrinks.add(new Cell(smaller));
            }
        }
        return shrinks;
    }
}
