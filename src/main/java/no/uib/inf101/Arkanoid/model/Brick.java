package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;


public class Brick {

    private CellPosition pos;
    private Color color;
    private boolean isDestroyed; 
    private CellContent cellContent;

    public Brick(CellPosition pos, Color color){
        this.pos = pos;
        this.color = color;
        this.isDestroyed = false;
        this.cellContent = CellContent.BASIC_BRICK;
    }


    // @Override
    // public Iterator<GridCell<CellContent>> iterator() {
    //     ArrayList<GridCell<CellContent>> list = new ArrayList<>();
    //     for (int i = 0; i < this.size; i++) {
    //         CellPosition cp = new CellPosition(this.pos.row(), this.pos.col() + i);
    //         list.add(new GridCell<CellContent>(cp, this.cellContent));
    //     }
    //     return list.iterator();
    // }

    public void isHit() {
        this.isDestroyed = true;
    }

    public CellPosition getPos(){
        return this.pos;
    }

    public boolean isDestroyed(){
        return this.isDestroyed;
    }

    public Color getColor(){
        return this.color;
    }

    public void setColor(Color color){
        this.color = color;
    }

    public CellContent getContent() {
        return this.cellContent;
    }

    public void changeContent(CellContent newContent) {
        this.cellContent = newContent;
    }


}
