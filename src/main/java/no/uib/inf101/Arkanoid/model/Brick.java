package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;


public class Brick implements Iterable<GridCell<Color>>{

    private CellPosition pos;
    private Color color;
    private final boolean[] shape;

    public Brick(CellPosition pos, Color color){
        this.pos = pos;
        this.color = color;
        this.shape = new boolean[] {true, true};
    }

    /*Setter konstruktøren private, og lager en metode (fabrikkmetode?)
    som oppretter nye brikker utenfor klassen. Slik at jeg enklere kan legge 
    til funksjoner til brikkene senere???????????
    */
    // static Brick createBrick(Color color) {
    //     return new Brick(new CellPosition(0, 0), color);
    // }


    @Override
    public Iterator<GridCell<Color>> iterator() {
        List<GridCell<Color>> list = new ArrayList<>();
        for (int  i=0; i<shape.length; i++) {
            CellPosition cp = new CellPosition(this.pos.row(), this.pos.col() + i);
            list.add(new GridCell<Color>(cp, this.color));
        }
        return list.iterator();
    }

    public CellPosition getPos(){
        return pos;
    }

    public boolean[] getShape(){
        return shape;
    }

    public Color getColor(){
        return color;
    }
}
