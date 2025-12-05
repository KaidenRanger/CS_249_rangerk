package edu.rangerk.assign06;

import edu.rangerk.assign04.GameBoard;

public class Rat extends Creature {

    public Rat() {
        super();
    }

    public Rat(int row, int col) {
        super(row, col);
    }

    @Override
    public String toString() {
        return "Rat at " + getRow() + "," + getCol();
    }

    @Override
    public void draw(GameBoard map) {
        map.setPos(getRow(), getCol(), 'R');
    }
}
