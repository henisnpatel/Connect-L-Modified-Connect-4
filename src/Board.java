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
        int count=0;//keeps track of how the sequence of same pieces in a row
        int startposition=0;//saves the value of the starting position of the sequence
        int[] line = new int[board[0].length];//array used to store the column positions of the sequence
        for (int column = 0; column < columnCount(board); column++) {
            if(board[row][column]==piece) {//if piece is found then everything below executes
                line[count] = column;//stores the column positions of the pieces in array and can be used anytime
                count++;
                if (count >= length) {//checks if the desired length of the sequence is satisfied
                    if ((row < (board.length - 1)) && ((board[row + 1][line[count-1]] == piece))) {
                        return true;//checks for the perpendicular piece on the end of the sequence below the sequence row
                    } else if ((row > 0) && ((board[row - 1][line[count-1]] == piece))) {
                        return true;//checks for the perpendicular piece on the end of the sequence above the sequence row
                    }
                    if(count == length) {
                        startposition = line[0];//stores the position of when the first piece of the sequence is found
                    } else {
                        startposition += 1;//if perpendicular piece is not at the starting position then checks the one beside it
                    }
                    if ((row < (board.length - 1)) && (board[row + 1][startposition] == piece)) {
                        return true;//checks for the perpendicular piece on the start of the sequence below the sequence row
                    } else if ((row > 0) && ((board[row - 1][startposition] == piece))) {
                        return true;//checks for the perpendicular piece on the start of the sequence above the sequence row
                    }
                }
            } else {
                count = 0;//if sequence breaks because of not having a piece there then resets the counting variable
            }
        }
        return false;
    }

    /**
     *
     * @param board 2d integer array board
     * @param column column index of given sequence
     * @param piece either the red or blue piece
     * @param length length of the winning long side on the L shape
     * @return whether sequence has been made in vertical direction or not
     *
     */
    public static boolean winInColumn(int[][] board, int column, int piece, int length) {
        int count=0;//keeps track of how the sequence of same pieces in a row
        int startposition=0;//saves the value of the starting position of the sequence
        int[] line = new int[board.length];//array used to store the row positions of the sequence
        for (int row = 0; row < rowCount(board); row++) {
            if(board[row][column]==piece) {//if piece is found then everything below executes
                line[count] = row;//stores the row positions of the pieces in array and can be used anytime
                count++;
                if (count >= length) {//checks if the desired length of the sequence is satisfied
                    if ((column < (board[0].length - 1)) && ((board[line[count-1]][column + 1] == piece))) {
                        return true;//checks for the perpendicular piece on the end of the sequence right of the sequence column
                    } else if ((column > 0) && ((board[line[count-1]][column - 1] == piece))) {
                        return true;//checks for the perpendicular piece on the end of the sequence left the sequence column
                    }
                    if(count == length) {
                        startposition = line[0];//stores the position of when the first piece of the sequence is found
                    } else {
                        startposition += 1;//if perpendicular piece is not at the starting position then checks the one beside it
                    }
                    if ((column < (board[0].length - 1)) && (board[startposition][column + 1] == piece)) {
                        return true;//checks for the perpendicular piece on the start of the sequence right the sequence column
                    } else if ((column > 0) && ((board[startposition][column - 1] == piece))) {
                        return true;//checks for the perpendicular piece on the start of the sequence left the sequence column
                    }
                }
            } else {
                count = 0;//if sequence breaks because of not having a piece there then resets the counting variable
            }
        }
        return false;
    }

    /**
     *
     * @param board 2d integer array
     * @param piece either the red or the blue piece
     * @param length length of the sequence
     * @return whether sequence has been made in diagnol blackslash direction or not
     */

    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length) {
        for(int row = 0;row < rowCount(board);row++) {
            for (int column = 0; column < columnCount(board); column++) {
                if (board[row][column] == piece) {
                    int startingrow = 0;
                    int startingcolumn = 0;
                    int count = 0;
                    for (int diagnol = 0; diagnol < length; diagnol++) {
                        int newrow = row + diagnol;
                        int newcolumn = column + diagnol;
                        if (valid(board, newrow, newcolumn) && board[newrow][newcolumn] == piece) {
                            count++;
                            if (count == 1) {
                                startingrow = newrow;
                                startingcolumn = newcolumn;
                            }
                            if (count == length) {
                                if (valid(board, startingrow - 1, startingcolumn + 1) && board[startingrow - 1][startingcolumn + 1] == piece)
                                    return true;
                                else if (valid(board, startingrow + 1, startingcolumn - 1) && board[startingrow + 1][startingcolumn - 1] == piece)
                                    return true;
                                else if (valid(board, (newrow - 1), (newcolumn + 1)) && board[newrow - 1][newcolumn + 1] == piece)
                                    return true;
                                else if (valid(board, (newrow + 1), (newcolumn - 1)) && board[newrow + 1][newcolumn - 1] == piece)
                                    return true;
                            }
                        } else
                            count = 0;
                    }
                }
            }
        }
        return false;
    }
    /**
     *
     * @param board 2d integer array
     * @param piece either the red or the blue piece
     * @param length length of the sequence
     * @return whether sequence has been made in diagnol forwardslash direction or not
     */
    public static boolean winInDiagonalForwardSlash(int[][] board, int piece, int length) {
        for(int row = 0;row < rowCount(board);row++) {
            for (int column = columnCount(board)-1;column>=0; column--) {
                if (board[row][column] == piece) {
                    int startingrow = 0;
                    int startingcolumn = 0;
                    int count = 0;
                    for (int diagnol = 0; diagnol < length; diagnol++) {
                        int newrow = row + diagnol;
                        int newcolumn = column - diagnol;
                        if (valid(board, newrow, newcolumn) && board[newrow][newcolumn] == piece) {
                            count++;
                            if (count == 1) {
                                startingrow = newrow;
                                startingcolumn = newcolumn;
                            }
                            if (count == length) {
                                if (valid(board, startingrow + 1, startingcolumn + 1) && board[startingrow + 1][startingcolumn + 1] == piece)
                                    return true;
                                else if (valid(board, startingrow - 1, startingcolumn - 1) && board[startingrow - 1][startingcolumn - 1] == piece)
                                    return true;
                                else if (valid(board, (newrow + 1), (newcolumn + 1)) && board[newrow + 1][newcolumn + 1] == piece)
                                    return true;
                                else if (valid(board, (newrow - 1), (newcolumn - 1)) && board[newrow - 1][newcolumn - 1] == piece)
                                    return true;
                            }
                        } else
                            count = 0; // resets the sequence count
                    }
                }
            }
        }
        return false;
    }

    /**
     *
     * @param board 2d integer array board
     * @param piece either the red of the blue piece
     * @param length length of the winning sequence
     * @return a coordinate on the board where the player can win in one move or -1,-1 if there is no hint
     */
    public static int[] hint(int[][] board, int piece, int length){
        int[] hintcoordinate = {-1, -1};
        for(int cols = 0; cols < board[0].length; cols++){
            if (canPlay(board, cols)){
                play(board, cols, piece);
                if (won(board, piece, length)){
                    hintcoordinate[0] = removeLastPlay(board,cols);
                    hintcoordinate[1] = cols;
                    return(hintcoordinate);
                } else {
                    removeLastPlay(board,cols);
                }
            }
        }
        return(hintcoordinate);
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
