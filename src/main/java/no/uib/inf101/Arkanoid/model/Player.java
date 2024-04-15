package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;

public class Player implements Iterable<GridCell<CellContent>> {

    CellPosition pos;
    int size;
    Color color;
    CellContent content;
    ArkanoidBoard board;

    

    public Player(ArkanoidBoard board) {

        this.size = 3;
        this.color = Color.decode("#CE2029");
        this.content = CellContent.PLAYER_BRICK;
        this.board = board;
        StartPos();
    }

    private void StartPos() {
        int rows = board.rows();
        int cols = board.cols();
        this.pos = new CellPosition
            (rows - 2, (cols / 2) - (this.size / 2));

        placePlayer();
    }

    protected void placePlayer() {
        for (int i = 0; i < this.size; i++) {
            CellPosition newPos = new CellPosition(pos.row(), pos.col() + i);
            board.set(newPos, content);
        }
    }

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
