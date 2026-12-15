package cn.edu.gtiit.game2048;

import com.pholser.junit.quickcheck.From;
import com.pholser.junit.quickcheck.Property;
import com.pholser.junit.quickcheck.generator.InRange;
import com.pholser.junit.quickcheck.runner.JUnitQuickcheck;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.junit.Assume.assumeTrue;

/**
 * Properties of {@link Cell}. Each {@code @Property} method runs 100 times, on generated
 * arguments.
 */
@RunWith(JUnitQuickcheck.class)
public class CellProperties {

    /** A parameter constrained with an annotation: exponents from 1 to 30. */
    @Property
    public void everyPowerOfTwoFromTwoUpIsAValidTile(@InRange(minInt = 1, maxInt = 30) int exponent) {
        Cell cell = new Cell(1 << exponent);
        assertEquals(1 << exponent, cell.getValue());
        assertFalse(cell.isEmpty());
        assertTrue(cell.repOK());
    }

    /** Parameters produced by a generator of our own. */
    @Property
    public void canMergeWithIsSymmetric(@From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assertEquals(a.canMergeWith(b), b.canMergeWith(a));
    }

    /** Invariant: every cell the generator produces satisfies the representation invariant. */
    @Property
    public void everyGeneratedCellSatisfiesTheInvariant(@From(CellGenerator.class) Cell cell) {
        assertTrue("repOK failed for " + cell, cell.repOK());
        int value = cell.getValue();
        assertTrue("value " + value + " is neither 0 nor a power of two >= 2",
                value == 0 || (value >= 2 && Integer.bitCount(value) == 1));
        assertTrue("value " + value + " is greater than MAX_VALUE", value <= Cell.MAX_VALUE);
    }

    /** Consistency: canMergeWith is true exactly for two equal non-empty cells. */
    @Property
    public void canMergeWithMatchesTheSpecification(@From(CellGenerator.class) Cell a,
                                                    @From(CellGenerator.class) Cell b) {
        boolean expected = !a.isEmpty() && !b.isEmpty() && a.getValue() == b.getValue();
        assertEquals("canMergeWith(" + a + ", " + b + ")", expected, a.canMergeWith(b));
    }

    /** Postcondition: merging doubles the value and leaves both operands unchanged. */
    @Property
    public void mergeWithDoublesTheValueAndLeavesBothCellsUnchanged(
            @From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assumeTrue(a.canMergeWith(b) && a.getValue() < Cell.MAX_VALUE);
        int first = a.getValue();
        int second = b.getValue();

        Cell merged = a.mergeWith(b);

        assertEquals(first + second, merged.getValue());
        assertEquals(first, a.getValue());
        assertEquals(second, b.getValue());
        assertTrue(merged.repOK());
        assertFalse(merged.isEmpty());
    }

    /** Postcondition: merging cells that cannot merge throws IllegalArgumentException. */
    @Property
    public void mergeWithRejectsCellsThatCannotMerge(
            @From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assumeTrue(!a.canMergeWith(b));
        try {
            a.mergeWith(b);
            fail("merging " + a + " and " + b + " should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // The specification says so.
        }
    }

    /**
     * Postcondition: the constructor accepts exactly 0 and the powers of two of at least 2
     * (up to MAX_VALUE), and rejects every other int.
     */
    @Property
    public void constructorAcceptsExactlyZeroAndPowersOfTwoAtLeastTwo(
            @From(BoundaryIntGenerator.class) int value) {
        boolean valid = value == 0 || (value >= 2 && Integer.bitCount(value) == 1);
        if (valid) {
            Cell cell = new Cell(value);
            assertEquals(value, cell.getValue());
            assertTrue(cell.repOK());
        } else {
            try {
                new Cell(value);
                fail("the constructor accepted the invalid value " + value);
            } catch (IllegalArgumentException expected) {
                // The specification says so.
            }
        }
    }

    /** Postcondition: a merged value that would exceed MAX_VALUE is rejected. */
    @Property
    public void mergeWithRejectsAValueAboveMaxValue() {
        Cell largest = new Cell(Cell.MAX_VALUE);
        try {
            largest.mergeWith(largest);
            fail("merging " + Cell.MAX_VALUE + " with itself should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // The specification says so.
        }
        assertEquals(Cell.MAX_VALUE, largest.getValue());
    }

    /** Postcondition: a null argument is rejected with NullPointerException. */
    @Property
    public void mergeWithNullThrowsNullPointerException(@From(CellGenerator.class) Cell cell) {
        try {
            cell.mergeWith(null);
            fail("mergeWith(null) should throw NullPointerException");
        } catch (NullPointerException expected) {
            // The specification says so.
        }
    }

    /** Consistency: equals agrees with the value, hashCode and rejects other types. */
    @Property
    public void equalsIsConsistentWithHashCodeAndRejectsOtherTypes(
            @From(CellGenerator.class) Cell a, @From(CellGenerator.class) Cell b) {
        assertEquals(a.getValue() == b.getValue(), a.equals(b));
        if (a.equals(b)) {
            assertEquals(a.hashCode(), b.hashCode());
        }
        assertTrue(a.equals(a));
        assertFalse(a.equals(null));
        assertFalse(a.equals((Object) Integer.valueOf(a.getValue())));
        assertFalse(a.equals("not a cell"));
    }

    /** Postcondition: toString is a dot for an empty cell and the value otherwise. */
    @Property
    public void toStringRepresentsTheCell(@From(CellGenerator.class) Cell cell) {
        assertEquals(cell.isEmpty() ? "." : String.valueOf(cell.getValue()), cell.toString());
    }
}
