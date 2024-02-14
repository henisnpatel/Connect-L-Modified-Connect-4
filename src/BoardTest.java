import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;
/**
 * CPSC 233 W24 Assignment 1 BoardTest
 * Holds a helper deep copy
 * @author Henis Patel
 * @email henis.patel@ucalgary.ca
 * @version 1.0
 * UCID 30212728
 * Date: February 13, 2024
 * Tutorial 04
 */
/**
 * Used to make a copy of board before functions run, so that verify a function was non-destructive on board is easy
 *
 * @param board The board to make deep copy of
 * @return A deep copy of given board
 */

public class BoardTest {
    @Test
    public void testCreateBoard1() {
        int[][] board = Board.createBoard(4, 4);
        assertEquals(4, board.length);
        assertEquals(4, board[0].length);
        assertEquals(0, board[0][0]);
    }
    @Test
    public void testCreateBoard2() {
        int[][] board = Board.createBoard(4, 8);
        assertEquals(4, board.length);
        assertEquals(8, board[0].length);
    }
    @Test
    public void testCreateBoard3() {
        int[][] expected = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actual = Board.createBoard(4, 4);
        for (int i = 0; i < 4; i++) {
            assertEquals(expected[i], actual[i]);
        }
    }
    @Test
    public void testCreateBoard4() {
        int[][] expected = {
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0}
        };
        int[][] actual = Board.createBoard(7, 6);
        for (int i = 0; i < 6; i++) {
            assertEquals(expected[0][i], actual[0][i]);
        }
    }
    @Test
    public void testCreateBoard5() {
        int[][] board = Board.createBoard(8, 8);
        assertEquals(8, board.length);
        assertEquals(8, board[0].length);
        assertEquals(0, board[0][0]);
        assertEquals(0, board[3][4]);
    }
    @Test
    public void testRowCount1() {
        int[][] board = Board.createBoard(4, 5);
        assertEquals(4, Board.rowCount(board));
    }
    @Test
    public void testRowCount2() {
        int[][] board = Board.createBoard(6, 5);
        assertEquals(6, Board.rowCount(board));
    }
    @Test
    public void testRowCount3() {
        int[][] board = Board.createBoard(8, 8);
        int actual = Board.rowCount(board);
        int expected = 8;
        assertEquals(8, actual);
    }
    @Test
    public void testRowCount4() {
        int[][] board = new int[5][6];
        assertEquals(5, Board.rowCount(board));
    }
    @Test
    public void testRowCount5() {
        int[][] board = Board.createBoard(7, 4);
        int actual = Board.rowCount(board);
        int expected = 7;
        assertEquals(expected, actual);
    }
    @Test
    public void testColumnCount1() {
        int[][] board = Board.createBoard(6, 7);
        assertEquals(7, Board.columnCount(board));
    }
    @Test
    public void testColumnCount2() {
        int[][] board = Board.createBoard(5, 5);
        assertEquals(5, Board.columnCount(board));
    }
    @Test
    public void testColumnCount3() {
        int[][] board = Board.createBoard(8, 4);
        assertEquals(4, Board.columnCount(board));
    }
    @Test
    public void testColumnCount4() {
        int[][] board = Board.createBoard(7, 4);
        int actual = Board.columnCount(board);
        int expected = 4;
        assertEquals(expected, actual);
    }
    @Test
    public void testColumnCount5() {
        int[][] board = Board.createBoard(6, 5);
        int actual = Board.columnCount(board);
        int expected = 5;
        assertEquals(expected, actual);
    }
    @Test
    public void testValid1() {
        int[][] board = new int[4][6];
        assertEquals(true, Board.valid(board, 0, 0));
    }
    @Test
    public void testValid2() {
        int[][] board = Board.createBoard(6, 5);
        assertEquals(false, Board.valid(board, 3, 8));
    }
    @Test
    public void testValid3() {
        int[][] board = Board.createBoard(5, 7);
        assertEquals(true, Board.valid(board, 3, 3));
        assertEquals(false, Board.valid(board, -1, 3));

    }
    @Test
    public void testValid4() {
        int[][] board = Board.createBoard(4, 4);
        assertEquals(false, Board.valid(board, 4, 4));
    }
    @Test
    public void testValid5() {
        int[][] board = new int[8][4];
        assertEquals(true, Board.valid(board, 7, 3));
    }
    @Test
    public void testCanPlay1() {
        int[][] board = {
                {0, 1, 0, 0},
                {1, 1, 0, 0},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        assertTrue(Board.canPlay(board, 0));
        assertFalse(Board.canPlay(board, 1));
        assertTrue(Board.canPlay(board, 2));
    }

    @Test
    public void testCanPlay2() {
        int[][] board = {
                {0, 1, 0, 2, 0},
                {1, 1, 0, 1, 1},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2}
        };
        assertTrue(Board.canPlay(board, 0));
        assertFalse(Board.canPlay(board, 3));
        assertTrue(Board.canPlay(board, 4));

    }

    @Test
    public void testCanPlay3() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2}
        };
        boolean expected = false;
        assertTrue(Board.canPlay(board, 0));
        assertEquals(expected, Board.canPlay(board, 3));
        assertTrue(Board.canPlay(board, 2));
    }

    @Test
    public void testCanPlay4() {
        int[][] board = {
                {2, 1, 1, 1},
                {1, 1, 1, 2},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        for (int i=0;i<4;i++) {
            boolean actual = Board.canPlay(board, i);
            assertFalse(actual);

        }
    }
    @Test
    void testCanPlay5() {
        int[][] board = {
                {2, 2, 1, 0},
                {1, 1, 1, 2},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        for (int i=0;i<4;i++) {
            boolean expected=false;
            if(i==3){
                expected=true;
            }
            boolean actual = Board.canPlay(board, i);
            assertEquals(expected, actual);
        }
    }
    @Test
    public void testPlay1() {
        int[][] board = {
                {0, 0, 1, 0},
                {0, 0, 2, 0},
                {1, 0, 2, 0},
                {1, 2, 1, 0}
        };
        assertEquals(1, Board.play(board, 0, Board.RED));
        assertEquals(2, Board.play(board, 1, 2));
        assertEquals(-1, Board.play(board, 2, Board.BLU));
    }
    @Test
    public void testPlay2() {
        int[][] board = {
                {0, 0, 2, 2, 1},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2}
        };
        assertEquals(2, Board.play(board, 1, Board.RED));
        assertEquals(-1, Board.play(board, 2, Board.BLU));
        assertEquals(-1, Board.play(board, 3, 1));
        assertEquals(-1, Board.play(board, 4, Board.BLU));
    }
    @Test
    public void testPlay3() {
        int[][] board = {
                {0, 1, 0, 2, 0},
                {0, 1, 0, 1, 1},
                {0, 2, 0, 2, 1},
                {1, 2, 0, 1, 2}
        };
        assertEquals(2, Board.play(board, 0, Board.RED));
        assertEquals(0, Board.play(board, 4, Board.RED));
        assertEquals(-1, Board.play(board, 1, 2));
        assertEquals(3, Board.play(board, 2, Board.BLU));
    }
    @Test
    public void testPlay4() {
        int[][] board = {
                {0, 1, 0, 2, 0, 0},
                {0, 1, 0, 1, 1, 0},
                {0, 2, 0, 2, 1, 0},
                {1, 0, 2, 1, 2, 0},
                {2, 2, 1, 2, 1, 1}
        };
        assertEquals(2, Board.play(board, 0, Board.RED));
        assertEquals(4, Board.play(board, 5, Board.BLU));
    }
    @Test
    public void testPlay5() {
        int[][] board = {
                {0, 0, 1, 0},
                {0, 2, 2, 0},
                {1, 1, 2, 0},
                {1, 2, 1, 0}
        };
        assertEquals(1, Board.play(board, 0, 2));
        assertEquals(-1, Board.play(board, 2, Board.BLU));
        assertEquals(3, Board.play(board, 3, 1));
        assertEquals(0, Board.play(board, 1, 1));
    }
    @Test
    public void testRemoveLastPlay1() {
        int[][] board = {
                {0, 0, 1, 0},
                {0, 2, 2, 0},
                {1, 1, 2, 0},
                {1, 2, 1, 0}
        };
        assertEquals(-1, Board.removeLastPlay(board, 3));
        assertEquals(2, Board.removeLastPlay(board, 0));
    }
    @Test
    public void testRemoveLastPlay2() {
        int[][] board = {
                {0, 0, 1, 0},
                {0, 2, 2, 0},
                {1, 1, 2, 0},
                {1, 2, 1, 0}
        };
        assertEquals(1, Board.removeLastPlay(board, 1));
        assertEquals(0, Board.removeLastPlay(board, 2));
    }
    @Test
    public void testRemoveLastPlay3() {
        int[][] board = {
                {0, 1, 0, 2, 0, 0},
                {0, 1, 0, 1, 1, 0},
                {0, 2, 0, 2, 1, 0},
                {1, 0, 2, 1, 2, 0},
                {2, 2, 1, 2, 1, 1}
        };
        assertEquals(4, Board.removeLastPlay(board, 5));
        assertEquals(3, Board.removeLastPlay(board, 0));
    }
    @Test
    public void testRemoveLastPlay4() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2}
        };
        assertEquals(1, Board.removeLastPlay(board, 4));
        assertEquals(3, Board.removeLastPlay(board, 1));
    }
    @Test
    public void testRemoveLastPlay5() {
        int[][] board = {
                {2, 2, 1, 1},
                {1, 1, 1, 2},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        assertEquals(0, Board.removeLastPlay(board, 1));
        assertEquals(0, Board.removeLastPlay(board, 2));
        assertEquals(0, Board.removeLastPlay(board, 3));
        assertEquals(0, Board.removeLastPlay(board, 0));
    }
    @Test
    public void testFull1() {
        int[][] board = {
                {2, 2, 1, 1},
                {1, 1, 1, 2},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        assertTrue(Board.full(board));
    }
    @Test
    public void testFull2() {
        int[][] board = {
                {2, 2, 1, 1},
                {1, 1, 1, 2},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        assertTrue(Board.full(board));
    }
    @Test
    public void testFull3() {
        int[][] board = {
                {Board.EMP, Board.EMP, Board.EMP, Board.EMP},
                {Board.EMP, Board.EMP, Board.EMP, Board.EMP},
                {Board.EMP, Board.EMP, Board.EMP, Board.EMP},
                {Board.EMP, Board.EMP, Board.EMP, Board.EMP}
        };
        assertFalse(Board.full(board));
    }
    @Test
    public void testFull4() {
        int[][] board = {
                {Board.BLU, Board.EMP, Board.EMP, Board.BLU},
                {Board.RED, Board.EMP, Board.EMP, Board.RED},
                {Board.RED, Board.RED, Board.RED, Board.BLU},
                {Board.BLU, Board.BLU, Board.RED, Board.BLU}
        };
        assertFalse(Board.full(board));
    }
    @Test
    public void testFull5() {
        int[][] board = {
                {1, 2, 1, 1},
                {1, 1, 1, 1},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        assertTrue(Board.full(board));
    }
    @Test
    public void testWinInRow1() {
        int[][] board = {
                {0, 1, 0, 2, 0, 0},
                {0, 1, 1, 1, 1, 0},
                {0, 2, 2, 2, 1, 0},
                {1, 0, 2, 1, 2, 0},
                {2, 2, 1, 2, 1, 1}
        };
        assertEquals(true, Board.winInRow(board, 1, 1, 3));
        assertEquals(false, Board.winInRow(board, 2, 1, 3));
    }
    @Test
    public void testWinInRow2() {
        int[][] board = {
                {0, 1, 0, 2, 0, 0},
                {0, 1, 0, 1, 1, 0},
                {0, 2, 2, 2, 1, 0},
                {1, 0, 2, 1, 2, 0},
                {2, 2, 1, 2, 1, 1}
        };
        assertFalse(Board.winInRow(board, 2, 2, 3));
    }
    @Test
    public void testWinInRow3() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 1, 2},
                {2, 2, 2, 2, 1},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 1},
                {1, 2, 2, 1, 2}
        };
        assertEquals(false, Board.winInRow(board, 3, 2, 4));
    }
    @Test
    public void testWinInRow4() {
        int[][] board = {
                {1, 1, 0, 1, 1, 1},
                {1, 1, 0, 1, 1, 0},
                {1, 2, 0, 2, 1, 0},
                {1, 0, 2, 1, 2, 0},
                {2, 2, 1, 2, 1, 1}
        };
        assertEquals(false, Board.winInRow(board, 1, 1, 5));
    }
    @Test
    public void testWinInRow5() {
        int[][] board = {
                {0, 1, 0, 2, 0, 0},
                {0, 1, 0, 1, 1, 0},
                {0, 2, 0, 2, 1, 0},
                {1, 2, 2, 2, 2, 0},
                {2, 2, 1, 2, 1, 1}
        };
        assertEquals(true, Board.winInRow(board, 3, 2, 4));
    }
    @Test
    public void testWinInColumn1() {
        int[][] board = {
                {0, 0, 0, 0, 0},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 2, 2},
                {2, 1, 1, 2, 2},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 2},
                {1, 2, 2, 1, 2}
        };
        assertEquals(true, Board.winInColumn(board, 4, 2, 5));
    }
    @Test
    public void testWinInColumn2() {
        int[][] board = {
                {1, 2, 1, 0},
                {1, 1, 1, 1},
                {2, 2, 1, 2},
                {1, 2, 2, 1}
        };
        assertEquals(false, Board.winInColumn(board, 3, 1, 3));
    }
    @Test
    public void testWinInColumn3() {
        int[][] board = {
                {0, 1, 0, 2, 0, 0},
                {0, 1, 0, 2, 1, 0},
                {0, 2, 2, 2, 1, 1},
                {1, 0, 2, 1, 1, 1},
                {2, 2, 1, 2, 1, 2}
        };
        assertEquals(false, Board.winInColumn(board, 4, 1, 4));
    }
    @Test
    public void testWinInColumn4() {
        int[][] board = {
                {2, 2, 1, 0},
                {2, 1, 1, 0},
                {2, 1, 1, 2},
                {2, 2, 2, 1}
        };
        boolean actual = Board.winInColumn(board, 0, 2, 3);
        assertEquals(true, actual);
    }
    @Test
    public void testWinInColumn5() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 2, 2},
                {2, 2, 2, 2, 2},
                {1, 2, 2, 1, 1},
        };
        assertFalse(Board.winInColumn(board, 2, 2, 4));
    }
    @Test
    public void testWinInDiagonalBackslash1() {
        int[][] board = {
                {0, 0, 2, 2, 2},
                {2, 2, 1, 1, 1},
                {1, 1, 2, 2, 2},
                {2, 2, 2, 2, 2},
                {1, 2, 2, 1, 2}
        };
        assertEquals(true, Board.winInDiagonalBackslash(board, 2, 4));
    }
    @Test
    public void testWinInDiagonalBackslash2() {
        int[][] board = {
                {2, 2, 0, 1},
                {2, 1, 1, 0},
                {2, 1, 1, 2},
                {2, 2, 2, 1}
        };
        assertEquals(false, Board.winInDiagonalBackslash(board, 1, 3));
    }
    @Test
    public void testWinInDiagonalBackslash3() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 0, 1, 2, 1},
                {1, 0, 2, 2, 2},
                {1, 2, 2, 2, 2},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 2},
                {1, 2, 2, 1, 2}
        };
        assertEquals(true, Board.winInDiagonalBackslash(board, 2, 4));
    }
    @Test
    public void testWinInDiagonalBackslash4() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 1, 1, 2, 1},
                {1, 0, 1, 2, 2},
                {2, 2, 2, 1, 2},
                {1, 2, 2, 1, 1},
        };
        assertEquals(false, Board.winInDiagonalBackslash(board, 1, 4));
    }
    @Test
    public void testWinInDiagonalBackslash5() {
        int[][] board = {
                {0, 2, 0, 2, 0},
                {2, 1, 1, 2, 1},
                {1, 2, 2, 2, 2},
                {2, 2, 2, 2, 2},
        };
        assertEquals(true, Board.winInDiagonalBackslash(board, 2, 3));
    }
    @Test
    public void testWinInDiagonalForwardSlash1() {
        int[][] board = {
                {1, 0, 1},
                {2, 1, 0},
                {1, 2, 2},
                {2, 2, 1}
        };
        assertEquals(true, Board.winInDiagonalForwardSlash(board, 1, 3));
    }
    @Test
    public void testWinInDiagonalForwardSlash2() {
        int[][] board = {
                {2, 2, 0, 1},
                {2, 1, 1, 0},
                {2, 1, 1, 2},
                {2, 2, 2, 1}
        };
        assertEquals(false, Board.winInDiagonalForwardSlash(board, 1, 3));
    }
    @Test
    public void testWinInDiagonalForwardSlash3() {
        int[][] board = {
                {0, 2, 0, 2, 2},
                {2, 1, 1, 2, 1},
                {1, 2, 2, 2, 2},
                {2, 2, 2, 2, 2},
        };
        assertEquals(true, Board.winInDiagonalForwardSlash(board, 2, 4));
    }
    @Test
    public void testWinInDiagonalForwardSlash4() {
        int[][] board = {
                {0, 2, 0, 1, 0},
                {2, 1, 1, 2, 1},
                {1, 1, 1, 2, 2},
                {2, 2, 2, 2, 2},
        };
        assertEquals(false, Board.winInDiagonalForwardSlash(board, 1, 3));
    }
    @Test
    public void testWinInDiagonalForwardSlash5() {
        int[][] board = {
                {0, 0, 0, 2, 0},
                {2, 0, 1, 2, 1},
                {1, 2, 2, 2, 2},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 2},
                {1, 2, 1, 1, 2}
        };
        assertEquals(false, Board.winInDiagonalForwardSlash(board, 2, 4));
    }
    @Test
    public void testHint1() {
        int[][] board = {
                {0, 0, 0, 0},
                {1, 2, 1, 0},
                {1, 1, 2, 0},
                {2, 2, 1, 2}
        };
        int[] expectedHint = {1, 0};
        assertArrayEquals(expectedHint, Board.hint(board, 1, 3));

        int[] noHint = {-1, -1};
        assertArrayEquals(noHint, Board.hint(board, 2, 3));
    }
    @Test
    public void testHint2() {
        int[][] board = {
                {1, 0, 0, 0},
                {1, 2, 1, 0},
                {1, 2, 2, 0},
                {2, 2, 1, 2}
        };
        int[] expectedHint = {0, 1};
        assertArrayEquals(expectedHint, Board.hint(board, 1, 3));

        int[] noHint = {-1, -1};
        assertArrayEquals(noHint, Board.hint(board, 2, 3));
    }
    @Test
    public void testHint3() {
        int[][] board = {
                {1, 0, 0, 0},
                {1, 2, 1, 0},
                {2, 1, 2, 0},
                {2, 2, 1, 2}
        };
        int[] expectedHint = {0, 2};
        assertArrayEquals(expectedHint, Board.hint(board, 2, 3));

        int[] noHint = {-1, -1};
        assertArrayEquals(noHint, Board.hint(board, 1, 3));
    }
    @Test
    public void testHint4() {
        int[][] board = {
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0, 1},
                {1, 2, 2, 1, 2},
                {1, 2, 2, 1, 2},
                {2, 2, 1, 2, 2},
                {1, 2, 1, 1, 2}
        };
        int[] expectedHint = {1, 2};
        assertArrayEquals(expectedHint, Board.hint(board, 2, 4));

        int[] noHint = {-1, -1};
        assertArrayEquals(noHint, Board.hint(board, 1, 4));
    }
    @Test
    public void testHint5() {
        int[][] board = {
                {0, 0, 0, 0},
                {0, 1, 1, 0},
                {1, 1, 2, 0},
                {1, 2, 2, 2}
        };
        int[] expectedHint = {2, 3};
        assertArrayEquals(expectedHint, Board.hint(board, 2, 3));

        int[] noHint = {-1, -1};
        assertArrayEquals(noHint, Board.hint(board, 1, 3));
    }

}











    /*
    public int[][] deepCopy(int[][] board) {
        int[][] copy = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            copy[i] = Arrays.copyOf(board[i], board[i].length);
        }
        return copy;
    }

    @Test
    public void deepCopyTestWithoutDeepEquals() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        assertEquals(expected[0][0], actual[0][0]);
        assertEquals(expected[0][1], actual[0][1]);
    }


    @Test
    public void deepCopyTestNoChange() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        assertTrue(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestChangeEntryIn2D() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0][0] = 99;
        assertTrue(!Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestSet1DRefToDiffButIdenticalArray() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0] = new int[]{0, 1};
        assertTrue(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestSet1DRefToDiffArray() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0] = new int[]{0, 99};
        assertTrue(!Arrays.deepEquals(expected, actual));
    }
}
*/

