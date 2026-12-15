package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest2 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test1001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1001");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) 0.0d);
        int int13 = cell10.getValue();
        board2.setCell((int) (byte) 0, 4, cell10);
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board2);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet16 = board2.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board2);
        int int18 = board17.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1002");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        int int4 = board2.getSize();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet8 = board2.getEmptyPositions();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int14 = board13.getSize();
        int int15 = board13.getSize();
        boolean boolean16 = board13.hasEmptyCells();
        boolean boolean17 = board13.moveDown();
        boolean boolean18 = board13.moveUp();
        boolean boolean19 = board13.moveDown();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board13);
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet21 = board20.getEmptyPositions();
        boolean boolean22 = board2.equals((java.lang.Object) board20);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = board2.repOK();
            org.junit.Assert.fail("Expected exception of type java.lang.Error; message: Unresolved compilation problem: ??CheckRep cannot be resolved to a type?");
        } catch (java.lang.Error e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 35 + "'", int15 == 35);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1003");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        int int4 = board2.getSize();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet9 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertNotNull(positionSet9);
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1004");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, (int) '4');
        int int3 = position2.row();
        int int4 = position2.row();
        int int5 = position2.row();
        int int6 = position2.col();
        int int7 = position2.row();
        int int8 = position2.row();
        int int9 = position2.col();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int13 = board12.getScore();
        boolean boolean14 = board12.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        int int17 = cell15.getValue();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int21 = board20.getSize();
        boolean boolean22 = board20.isWinningBoard();
        int int23 = board20.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int27 = cell26.getValue();
        board20.setCell(2, 1, cell26);
        java.lang.String str29 = cell26.toString();
        boolean boolean30 = cell15.canMergeWith(cell26);
        boolean boolean31 = board12.equals((java.lang.Object) boolean30);
        cn.edu.gtiit.game2048.Cell cell34 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int35 = cell34.getValue();
        java.lang.String str36 = cell34.toString();
        java.lang.String str37 = cell34.toString();
        board12.setCell(3, 4, cell34);
        boolean boolean39 = cell34.isEmpty();
        boolean boolean40 = position2.equals((java.lang.Object) boolean39);
        int int41 = position2.row();
        java.lang.String str42 = position2.toString();
        java.lang.String str43 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 35 + "'", int21 == 35);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 2 + "'", int23 == 2);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 10 + "'", int41 == 10);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "(10, 52)" + "'", str42, "(10, 52)");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "(10, 52)" + "'", str43, "(10, 52)");
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1005");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int11 = board10.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean13 = board10.equals((java.lang.Object) direction12);
        boolean boolean14 = board10.hasEmptyCells();
        boolean boolean15 = board2.equals((java.lang.Object) board10);
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int17 = cell16.getValue();
        java.lang.String str18 = cell16.toString();
        java.lang.String str19 = cell16.toString();
        int int20 = cell16.getValue();
        int int21 = cell16.getValue();
        java.lang.String str22 = cell16.toString();
        cn.edu.gtiit.game2048.Board.Position position25 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 1);
        boolean boolean26 = cell16.equals((java.lang.Object) position25);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        boolean boolean29 = cell16.equals((java.lang.Object) cell28);
        cn.edu.gtiit.game2048.Board board32 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int33 = board32.getSize();
        boolean boolean34 = board32.isWinningBoard();
        int int35 = board32.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int39 = cell38.getValue();
        board32.setCell(2, 1, cell38);
        java.lang.String str41 = cell38.toString();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int45 = board44.getSize();
        int int46 = board44.getSize();
        boolean boolean47 = board44.hasEmptyCells();
        boolean boolean48 = board44.moveDown();
        boolean boolean49 = board44.moveLeft();
        boolean boolean50 = board44.isLosingBoard();
        boolean boolean51 = cell38.equals((java.lang.Object) boolean50);
        boolean boolean52 = cell28.canMergeWith(cell38);
        boolean boolean53 = board10.equals((java.lang.Object) cell28);
        cn.edu.gtiit.game2048.Board board56 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int57 = board56.getSize();
        cn.edu.gtiit.game2048.Board.Position position60 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (byte) 100);
        cn.edu.gtiit.game2048.Board board63 = new cn.edu.gtiit.game2048.Board(97, (long) (short) 10);
        boolean boolean64 = position60.equals((java.lang.Object) (short) 10);
        boolean boolean65 = board56.equals((java.lang.Object) boolean64);
        cn.edu.gtiit.game2048.Board board66 = new cn.edu.gtiit.game2048.Board(board56);
        boolean boolean67 = board10.equals((java.lang.Object) board56);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 35 + "'", int33 == 35);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 2 + "'", int35 == 2);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 35 + "'", int45 == 35);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 35 + "'", int46 == 35);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 35 + "'", int57 == 35);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1006");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) 0);
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1007");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        boolean boolean2 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 2048);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(2, (long) ' ');
        boolean boolean9 = board8.moveLeft();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean11 = board5.equals((java.lang.Object) board10);
        cn.edu.gtiit.game2048.Cell cell14 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int18 = board17.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean20 = board17.equals((java.lang.Object) direction19);
        boolean boolean21 = board17.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) 0.0d);
        int int28 = cell25.getValue();
        board17.setCell((int) (byte) 0, 4, cell25);
        boolean boolean30 = cell14.canMergeWith(cell25);
        boolean boolean31 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        int int34 = cell32.getValue();
        cn.edu.gtiit.game2048.Board board37 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int38 = board37.getSize();
        boolean boolean39 = board37.isWinningBoard();
        int int40 = board37.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int44 = cell43.getValue();
        board37.setCell(2, 1, cell43);
        java.lang.String str46 = cell43.toString();
        boolean boolean47 = cell32.canMergeWith(cell43);
        boolean boolean48 = cell14.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell49 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board board52 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int53 = board52.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction54 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean55 = board52.equals((java.lang.Object) direction54);
        boolean boolean56 = board52.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean62 = cell60.equals((java.lang.Object) 0.0d);
        int int63 = cell60.getValue();
        board52.setCell((int) (byte) 0, 4, cell60);
        boolean boolean65 = cell49.canMergeWith(cell60);
        boolean boolean66 = cell14.canMergeWith(cell60);
        board5.setCell((int) (short) 0, 0, cell14);
        boolean boolean68 = cell1.canMergeWith(cell14);
        boolean boolean69 = cell14.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 35 + "'", int18 == 35);
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction19.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 35 + "'", int38 == 35);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 2 + "'", int40 == 2);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 35 + "'", int53 == 35);
        org.junit.Assert.assertTrue("'" + direction54 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction54.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 0 + "'", int63 == 0);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1008");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        int int2 = cell0.getValue();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int6 = board5.getSize();
        boolean boolean7 = board5.isWinningBoard();
        int int8 = board5.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell11 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int12 = cell11.getValue();
        board5.setCell(2, 1, cell11);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = cell0.canMergeWith(cell11);
        int int16 = cell0.getValue();
        java.lang.String str17 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1009");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(2048);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, (int) 'a', cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 97) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1010");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) (short) 0);
        int int3 = board2.getSize();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1011");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) 0.0d);
        int int13 = cell10.getValue();
        board2.setCell((int) (byte) 0, 4, cell10);
        boolean boolean15 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean17 = board16.moveRight();
        boolean boolean18 = board16.moveDown();
        boolean boolean19 = board16.isWinningBoard();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean21 = board16.move(direction20);
        java.lang.Class<?> wildcardClass22 = direction20.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1012");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) 0.0d);
        int int13 = cell10.getValue();
        board2.setCell((int) (byte) 0, 4, cell10);
        boolean boolean15 = board2.hasEmptyCells();
        int int16 = board2.getScore();
        boolean boolean17 = board2.moveLeft();
        boolean boolean18 = board2.moveRight();
        boolean boolean19 = board2.isWinningBoard();
        boolean boolean20 = board2.isFull();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1013");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        int int3 = cell1.getValue();
        int int4 = cell1.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1014");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (short) 1);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int6 = board5.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean8 = board5.equals((java.lang.Object) direction7);
        boolean boolean9 = board5.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) 0.0d);
        int int16 = cell13.getValue();
        board5.setCell((int) (byte) 0, 4, cell13);
        boolean boolean18 = board5.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet19 = board5.getEmptyPositions();
        int int20 = board5.getSize();
        boolean boolean21 = board5.isWinningBoard();
        cn.edu.gtiit.game2048.Board board22 = new cn.edu.gtiit.game2048.Board(board5);
        cn.edu.gtiit.game2048.Board board25 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int26 = board25.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction27 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean28 = board25.equals((java.lang.Object) direction27);
        boolean boolean29 = board25.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) 0.0d);
        int int36 = cell33.getValue();
        board25.setCell((int) (byte) 0, 4, cell33);
        boolean boolean38 = board25.isLosingBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet39 = board25.getEmptyPositions();
        int int40 = board25.getSize();
        boolean boolean41 = board25.isWinningBoard();
        boolean boolean42 = board25.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction43 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean44 = board25.move(direction43);
        boolean boolean45 = board5.move(direction43);
        boolean boolean46 = board2.move(direction43);
        int int47 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 35 + "'", int20 == 35);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 35 + "'", int26 == 35);
        org.junit.Assert.assertTrue("'" + direction27 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction27.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(positionSet39);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 35 + "'", int40 == 35);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + direction43 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction43.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1015");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean8 = board2.move(direction7);
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.hasEmptyCells();
        boolean boolean12 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1016");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (short) 100);
        boolean boolean3 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1017");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getScore();
        boolean boolean5 = board2.equals((java.lang.Object) (short) 1);
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '#', (long) (byte) 1);
        boolean boolean12 = board2.equals((java.lang.Object) (byte) 1);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1018");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        int int4 = board2.getSize();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.hasEmptyCells();
        int int12 = board2.getScore();
        boolean boolean13 = board2.moveLeft();
        boolean boolean14 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1019");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) 0.0d);
        int int13 = cell10.getValue();
        board2.setCell((int) (byte) 0, 4, cell10);
        boolean boolean15 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean17 = board16.hasEmptyCells();
        boolean boolean18 = board16.isWinningBoard();
        boolean boolean19 = board16.moveUp();
        boolean boolean20 = board16.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1020");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 0);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1021");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, (int) '4');
        int int3 = position2.row();
        int int4 = position2.col();
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int9 = board8.getSize();
        cn.edu.gtiit.game2048.Cell cell12 = board8.getCell(10, 0);
        int int13 = board8.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet14 = board8.getEmptyPositions();
        boolean boolean15 = position2.equals((java.lang.Object) board8);
        boolean boolean16 = board8.moveLeft();
        int int17 = board8.getSize();
        boolean boolean18 = board8.isWinningBoard();
        java.lang.Class<?> wildcardClass19 = board8.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1022");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        int int4 = cell0.getValue();
        java.lang.String str5 = cell0.toString();
        int int6 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        java.lang.String str9 = cell7.toString();
        java.lang.String str10 = cell7.toString();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int14 = board13.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction15 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean16 = board13.equals((java.lang.Object) direction15);
        boolean boolean17 = board13.isLosingBoard();
        boolean boolean18 = cell7.equals((java.lang.Object) boolean17);
        boolean boolean19 = cell0.canMergeWith(cell7);
        boolean boolean20 = cell7.isEmpty();
        int int21 = cell7.getValue();
        java.lang.String str22 = cell7.toString();
        boolean boolean23 = cell7.isEmpty();
        boolean boolean24 = cell7.isEmpty();
        int int25 = cell7.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + direction15 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction15.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1023");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        int int4 = cell0.getValue();
        int int5 = cell0.getValue();
        java.lang.String str6 = cell0.toString();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 1);
        boolean boolean10 = cell0.equals((java.lang.Object) position9);
        java.lang.String str11 = position9.toString();
        int int12 = position9.row();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(0, 1)" + "'", str11, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1024");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean5 = board2.equals((java.lang.Object) direction4);
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) 0.0d);
        int int13 = cell10.getValue();
        board2.setCell((int) (byte) 0, 4, cell10);
        boolean boolean15 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board2);
        int int17 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int21 = board20.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean23 = board20.equals((java.lang.Object) direction22);
        boolean boolean24 = board20.isWinningBoard();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet25 = board20.getEmptyPositions();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int29 = board28.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction30 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean31 = board28.equals((java.lang.Object) direction30);
        boolean boolean32 = board28.isLosingBoard();
        cn.edu.gtiit.game2048.Board.Direction direction33 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean34 = board28.move(direction33);
        boolean boolean35 = board20.move(direction33);
        boolean boolean36 = board2.move(direction33);
        cn.edu.gtiit.game2048.Board board39 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 2048);
        cn.edu.gtiit.game2048.Board board40 = new cn.edu.gtiit.game2048.Board(board39);
        int int41 = board39.getSize();
        cn.edu.gtiit.game2048.Board board44 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 0);
        int int45 = board44.getSize();
        cn.edu.gtiit.game2048.Cell cell48 = board44.getCell(10, 0);
        int int49 = board44.getSize();
        java.util.Set<cn.edu.gtiit.game2048.Board.Position> positionSet50 = board44.getEmptyPositions();
        boolean boolean52 = board44.equals((java.lang.Object) "(10, 52)");
        boolean boolean53 = board44.addRandomTile();
        boolean boolean54 = board44.isFull();
        cn.edu.gtiit.game2048.Board board57 = new cn.edu.gtiit.game2048.Board(2, (long) ' ');
        boolean boolean58 = board57.moveLeft();
        cn.edu.gtiit.game2048.Board board59 = new cn.edu.gtiit.game2048.Board(board57);
        cn.edu.gtiit.game2048.Board.Direction direction60 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean61 = board57.move(direction60);
        boolean boolean62 = board44.move(direction60);
        boolean boolean63 = board39.move(direction60);
        boolean boolean64 = board2.move(direction60);
        boolean boolean65 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 2 + "'", int17 == 2);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 35 + "'", int21 == 35);
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(positionSet25);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 35 + "'", int29 == 35);
        org.junit.Assert.assertTrue("'" + direction30 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction30.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + direction33 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction33.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 52 + "'", int41 == 52);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 35 + "'", int45 == 35);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 35 + "'", int49 == 35);
        org.junit.Assert.assertNotNull(positionSet50);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + direction60 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction60.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
    }
}

