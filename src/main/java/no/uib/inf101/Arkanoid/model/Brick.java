package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;


public class Brick {

    private CellPosition pos;
    private Color color;
    private boolean isDestroyed; //Kan jeg definere fasong på en annen måte? Bruker ikke boolean til noe..
    private char property;

    public Brick(CellPosition pos, Color color){
        this.pos = pos;
        this.color = color;
        this.isDestroyed = false;
        this.property = '-'; 
    }


    // @Override
    // public Iterator<GridCell<Color>> iterator() {
    //     List<GridCell<Color>> list = new ArrayList<>();
    //     for (int  i=0; i<shape.length; i++) {
    //         CellPosition cp = new CellPosition(this.pos.row(), this.pos.col() + i);
    //         list.add(new GridCell<Color>(cp, this.color));
    //     }
    //     return list.iterator();
    // }

    public Brick addProperty(char property) {
        return null;
    }

    public CellPosition getPos(){
        return pos;
    }

    public boolean isDestroyed(){
        return isDestroyed;
    }

    public Color getColor(){
        return color;
    }
}
