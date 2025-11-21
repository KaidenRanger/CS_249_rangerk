package edu.rangerk.assign04;

public class Box {
    private final int startRow;
    private final int startCol;
    private final int endRow;
    private final int endCol;
    private final boolean filled;
    private final char drawChar;

    public Box(int sr, int sc, int er, int ec, boolean filled, char drawChar) {
        this.startRow = sr;
        this.startCol = sc;
        this.endRow = er;
        this.endCol = ec;
        this.filled = filled;
        this.drawChar = drawChar;
    }

    @Override
    public String toString() {
        if (filled) {
            return "Filled Box from (" + startRow + "," + startCol +
                    ") to (" + endRow + "," + endCol +
                    ") with char '" + drawChar + "'";
        } else {
            return "Box from (" + startRow + "," + startCol +
                    ") to (" + endRow + "," + endCol +
                    ") with char '" + drawChar + "'";
        }
    }

    public void draw(GameBoard s) {
        for (int r = startRow; r <= endRow; r++) {
            for (int c = startCol; c <= endCol; c++) {
                if (filled) {
                    s.setPos(r, c, drawChar);
                } else {
                    if (r == startRow || r == endRow || c == startCol || c == endCol) {
                        s.setPos(r, c, drawChar);
                    }
                }
            }
        }
    }
}
