package edu.rangerk.assign04;

public class GameBoard {
    private char[][] board;
    private char fillChar;
    private int rowCnt;
    private int colCnt;

    public GameBoard(int rowCnt, int colCnt, char fillChar) {
        this.rowCnt = rowCnt;
        this.colCnt = colCnt;
        this.fillChar = fillChar;
        this.board = new char[rowCnt][colCnt];
        clear();
    }

    public void clear() {
        for(int r = 0; r < rowCnt; r++) {
            for (int c = 0; c < colCnt; c++) {
                board[r][c] = fillChar;
            }
        }
    }
    public void clearBoard(char fill) {
        this.fillChar = fill;
        for (int r = 0; r < rowCnt; r++) {
            for (int c = 0; c < colCnt; c++) {
                board[r][c] = fill;
            }
        }
    }

    public int GetRowCnt() {
        return rowCnt;
    }
    public int GetColCnt() {
        return colCnt;
    }
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < rowCnt && col >= 0 && col < colCnt;
    }
    public char GetPos(int row, int col) {
        if (isValidPosition(row, col)) {
            return board[row][col];
        }
        else {
            return ' ';
        }
    }
    public boolean setPos(int row, int col, char c) {
        if (isValidPosition(row, col)) {
            board[row][col] = c;
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public String toString() {
        return rowCnt + " x " + colCnt + " GameBoard (default: " + fillChar + ")";
    }
    public String getBoardString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < rowCnt; r++) {
            for (int c = 0; c < colCnt; c++) {
                sb.append(board[r][c]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
