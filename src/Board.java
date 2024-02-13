import java.util.Arrays;
/**
 * CPSC 233 W24 Assignment 1 use to make Board.java
 * @author Henis Patel
 * @email henis.patel@ucalgary.ca
 * @version 1.0
 * UCID 30212728
 * Date: February 13, 2024
 * Tutorial 04
 */
public class Board {

    /**
     * No piece in board (empty)
     */
    public static final int EMP = Game.EMP;
    /**
     * Connect-L Red Piece
     */
    public static final int RED = Game.RED;
    /**
     * Connect-L Blue Piece
     */
    public static final int BLU = Game.BLU;

    //Students should enter their functions below here

    /**
     *
     * @param rows integer number of rows
     * @param columns integer number of columns
     * @return 2d integer array, showing the board
     */
    public static int[][] createBoard(int rows, int columns) { //creating the game board
        return new int[rows][columns];
    }

    /**
     *
     * @param board 2d array of the board
     * @return the number of rows in the board
     */
    public static int rowCount(int[][] board){ // counting the number of rows in the board
        return board.length;
    }

    /**
     *
     * @param board 2d array of the board
     * @return the number of columns in the board
     */
    public static int columnCount(int[][] board){ // counting the number of columns in the board
        return board[0].length;
    }

    /**
     *
     * @param board 2d array showing the board
     * @param row integer row index
     * @param column integer column index
     * @return whether row and column indices are in the range or not
     */
    public static boolean valid(int[][] board, int row, int column){
        if(row>=0 && row<rowCount(board) && column>=0 && column<columnCount(board)){ // if statement is true then row and column are in the range
            return true;
        }
        return false; // otherwise false for being out of range
    }

    /**
     *
     * @param board 2d integer array of board
     * @param column column index
     * @return whether another piece can be played in the specified column or not
     */
    public static boolean canPlay(int[][] board, int column) {
        for(int row = (board.length - 1); row>=0; row--)
            if(board[0][column]==0){ // if space is empty boolean returns true otherwise false
                return true;
        }
        return false;
    }

    /**
     *
     * @param board 2d integer array of board
     * @param column column index
     * @param piece integer, either the red or blue piece being played
     * @return the index of the row the piece stopped at otherwise -1 if there is no room to play another piece
     */
    public static int play(int[][] board, int column, int piece) {
        for(int row = (board.length-1); row>=0; row--){ //iterates through each row to figure out where the piece should stop
            if(board[row][column]==0){
                board[row][column] = piece; //assigns the piece at this location
                return row;
            }
        }
        return -1;
    }

    /**
     *
     * @param board 2d integer array of board
     * @param column column index
     * @return the row where the last piece was removed from otherwise -1 if there was nothing to remove in that column
     */
    public static int removeLastPlay(int[][] board, int column) {
        for(int row = 0; row<board.length; row++){ // iterates through each row to figure out which row the piece stopped at
            if(board[row][column]!=0){
                board[row][column] = 0;//removes the piece at this location making the space empty
                return row;
            }
        }
        return -1;
    }

    /**
     *
     * @param board 2d array of board
     * @return true if the board is filled with pieces and no empty spot otherwise false for having empty spots
     */
    public static boolean full(int[][] board) {
        for(int[] row : board){ //loops through each row in the board
            for(int column : row){ //loops through each column in the iterated row
                if(column==0){ //if spot empty returns false
                    return false;
                }
            }
        }
        return true;
    }

    /**
     *
     * @param board 2d integer array of board
     * @param row row index of given sequence
     * @param piece either the red or blue piece
     * @param length length of the winning long side on the L shape
     * @return whether sequence has been made in horizontal direction or not
     */
    public static boolean winInRow(int[][] board, int row, int piece, int length) {
        int count=0;
        int startposition=0;
        int[] line = new int[board[0].length];
        for (int column = 0; column < columnCount(board); column++) {
            if(board[row][column]==piece) {
                line[count] = column;
                count++;
                if (count >= length) {
                    if ((row < (board.length - 1)) && ((board[row + 1][line[count-1]] == piece))) {
                        return true;
                    } else if ((row > 0) && ((board[row - 1][line[count-1]] == piece))) {
                        return true;
                    }
                    if(count == length) {
                        startposition = line[0];
                    } else {
                        startposition += 1;
                    }
                    if ((row < (board.length - 1)) && (board[row + 1][startposition] == piece)) {
                        return true;
                    } else if ((row > 0) && ((board[row - 1][startposition] == piece))) {
                        return true;
                    }
                }
            } else {
                count = 0;
            }
        }
        return false;
    }

    /**
     *
     * @param board 2d integer array board
     * @param column
     * @param piece
     * @param length
     * @return
     */
    public static boolean winInColumn(int[][] board, int column, int piece, int length) {
        int count=0;
        int startposition=0;
        int[] line = new int[board.length];
        for (int row = 0; row < rowCount(board); row++) {
            if(board[row][column]==piece) {
                line[count] = row;
                count++;
                if (count >= length) {
                    if ((column < (board[0].length - 1)) && ((board[line[count-1]][column+1] == piece))) {
                        return true;
                    } else if ((column > 0) && ((board[line[count-1]][column-1] == piece))) {
                        return true;
                    }
                    if(count == length) {
                        startposition = line[0];
                    } else {
                        startposition += 1;
                    }
                    if ((column < (board[0].length - 1)) && (board[startposition][column+1] == piece)) {
                        return true;
                    } else if ((column > 0) && ((board[startposition][column-1] == piece))) {
                        return true;
                    }
                }
            } else{
                count = 0;
            }
        }
        return false;
    }

    /**
     *
     * @param board
     * @param piece
     * @param length
     * @return
     */
    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length) {
        for(int row=0; row<rowCount(board); row++) {
            for (int column=0; column<columnCount(board); column++) {
                if (board[row][column] == piece){
                    int count=0;
                    for(int diagnonl=0; diagnonl<length; diagnonl++) {
                        int newrow = row + diagnonl;
                        int newcolumn = column + diagnonl;
                        if (valid(board, newrow, newcolumn) && (board[newrow][newcolumn] == piece)) {
                            count++;
                        } else if (valid(board, newrow, newcolumn) && (board[newrow][newcolumn] != piece)) {
                            count = 0;
                        }

                        if (count == length) {
                            if (valid(board, newrow - 1, newcolumn + 1) && board[newrow - 1][newcolumn + 1] == piece) {
                                return true;//checking l-shape at starting point in right side
                            }
                            else if (valid(board, newrow + 1, newcolumn - 1) && board[newrow + 1][newcolumn - 1] == piece) {
                                return true;//checking l-shape at starting point in left side
                            }
                            else if (valid(board, (newrow + length), (newcolumn + length - 2)) && board[newrow + length][newcolumn + length - 2] == piece) {
                                return true;//checking l-shape at ending point in left side
                            }
                            else if (valid(board, (newrow + length - 2), (newcolumn + length)) && board[newrow + length - 2][newcolumn + length] == piece) {
                                return true;//checking l-shape at ending point in right side
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
/*
    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length) {
        int c=0;
        for(int i=0;i < rowCount(board);i++) {
            for (int j = 0; j < columnCount(board); j++) {
                int first_l_p_row = i;//getting the starting position of L-shape at first index
                int first_l_p_column = j;//getting the ending position of L-shape at last index
                for (int k = 0; k < length; k++) {//running the loop for checking sequential pieces in backslash diagonal
                    if (valid(board, first_l_p_row + k, first_l_p_column + k) && (board[first_l_p_row + k][first_l_p_column + k] == piece))
                        c++;//counting the sequence
                }
                if (c == length) {
                    if (valid(board, first_l_p_row - 1, first_l_p_column + 1) && board[first_l_p_row - 1][first_l_p_column + 1] == piece)
                        return true;//checking l-shape at starting point in right side
                    if (valid(board, first_l_p_row + 1, first_l_p_column - 1) && board[first_l_p_row + 1][first_l_p_column - 1] == piece)
                        return true;//checking l-shape at starting point in left side
                    if (valid(board, (first_l_p_row + length), (first_l_p_column + length - 2)) && board[first_l_p_row + length][first_l_p_column + length - 2] == piece)
                        return true;//checking l-shape at ending point in left side
                    if (valid(board, (first_l_p_row + length - 2), (first_l_p_column + length)) && board[first_l_p_row + length - 2][first_l_p_column + length] == piece)
                        return true;//checking l-shape at ending point in right side
                }
                c = 0;//resetting the count if sequence is broken
            }
        }
        return false;
    }
*/
    /**
     *
     * @param board
     * @param piece
     * @param length
     * @return
     */
    public static boolean winInDiagonalForwardSlash(int[][] board, int piece, int length) {
        return false;
    }

    /**
     *
     * @param board
     * @param piece
     * @param length
     * @return
     */
    public static int[] hint(int[][] board, int piece, int length) {
        int winningrow;
        for(int column=0; column<columnCount(board); column++){
            if (canPlay(board, column)){
                play(board, column, piece);
                if (won(board, piece, length)){
                    winningrow = removeLastPlay(board, column);
                    return new int[]{winningrow, column};
                } else{
                    removeLastPlay(board, column);
                }
            }
        }
        return new int[]{-1,-1};
    }

    //Students should enter their functions above here
    /**
     * Is there a win in given board in any row of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any row
     * @return True if there is length in any row, False otherwise
     */
    private static boolean winInAnyRow(int[][] board, int piece, int length) {
        for (int row = 0; row < board.length; row++) {
            if (winInRow(board, row, piece, length)) {
                return true;
            }
        }
        return false;
    }


    /**
     * Is there a win in given board in any column of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any column
     * @return True if there is length in any column, False otherwise
     */
    private static boolean winInAnyColumn(int[][] board, int piece, int length) {
        for (int col = 0; col < board[0].length; col++) {
            if (winInColumn(board, col, piece, length)) {
                return true;
            }
        }
        return false;
    }


    /**
     * Is there a win in given board in any diagonal of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any diagonal
     * @return True if there is length in any diagonal /\, False otherwise
     */
    private static boolean winInAnyDiagonal(int[][] board, int piece, int length) {
        return winInDiagonalBackslash(board, piece, length) || winInDiagonalForwardSlash(board, piece, length);
    }


    /**
     * Has the given piece won the board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to check for a win
     * @return True if piece has won
     */
    public static boolean won(int[][] board, int piece, int length) {
        return winInAnyRow(board, piece, length) || winInAnyColumn(board, piece, length) || winInAnyDiagonal(board, piece, length);
    }

    /**
     * This function determines if the game is complete due to a win or tie by either player
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @return True if game is complete, False otherwise
     */
    public static boolean isGameOver(int[][] board, int length) {
        return full(board) || won(board, RED, length) || won(board, BLU, length);
    }

}
