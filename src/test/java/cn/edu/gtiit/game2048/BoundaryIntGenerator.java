package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.generator.GenerationStatus;
import com.pholser.junit.quickcheck.generator.Generator;
import com.pholser.junit.quickcheck.random.SourceOfRandomness;

/**
 * Generator of ints aimed at the boundary values of {@link Cell}'s constructor: the int
 * extremes, negative values, 0, 1, the smallest tiles, non-powers of two, and powers of
 * two up to {@link Cell#MAX_VALUE}. Built-in int generators almost never produce values
 * such as {@link Integer#MIN_VALUE}.
 */
public class BoundaryIntGenerator extends Generator<Integer> {

    private static final int[] VALUES = {
            Integer.MIN_VALUE, Integer.MIN_VALUE + 1, -1, -2, -8, -1024,
            0, 1, 2, 3, 4, 6, 8, 12, 16, 100, 1024, 2048,
            1 << 30, Integer.MAX_VALUE,
    };

    public BoundaryIntGenerator() {
        super(Integer.class);
    }

    @Override
    public Integer generate(SourceOfRandomness random, GenerationStatus status) {
        return VALUES[random.nextInt(0, VALUES.length - 1)];
    }
}
