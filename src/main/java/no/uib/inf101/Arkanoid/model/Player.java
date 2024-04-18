package no.uib.inf101.Arkanoid.model;

import java.util.ArrayList;
import java.util.Iterator;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public class Player implements Iterable<GridCell<CellContent>> {

    private CellPosition pos;
    private int size;
    private final CellContent content;
    
    public Player() {
        this.pos = new CellPosition(0, 0);
        this.size = 3;
        this.content = CellContent.PLAYER_BRICK; 
    }

    private Player(int size, CellPosition pos) {
        this.size = size;
        this.pos = pos;
        this.content = CellContent.PLAYER_BRICK;
    }


    public Player shiftedBy(int move) {
        CellPosition newPos = new CellPosition(this.pos.row(), this.pos.col() + move);
        return new Player(this.size, newPos);
    }

    public void startPos(GridDimension gd) {
        int newRow = gd.rows() - 2;
        int newCol = (gd.cols() / 2) - (this.size / 2);
        this.pos = new CellPosition(newRow, newCol);
    }

    public CellPosition getPos() {
        return this.pos;
    }

    public CellContent getContent() {
        return this.content;
    }

    public int getSize() {
        return this.size;
    }


    @Override
    public Iterator<GridCell<CellContent>> iterator() {
        ArrayList<GridCell<CellContent>> list = new ArrayList<>();
        int row = this.pos.row();
        int col = this.pos.col();
        for (int i = 0; i < this.size; i++) {
            list.add(new GridCell<CellContent>(new CellPosition(row, col + i), this.content));
        }
        return list.iterator();
    }

}
