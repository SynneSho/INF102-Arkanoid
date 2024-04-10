package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.grid.CellPosition;


public class Brick {

    private CellPosition pos;
    private Color color;
    private boolean isDestroyed; 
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

    public void isHit() {
        this.isDestroyed = true;
    }


    public Brick addProperty(char property) {
        return null; //Må implementere senere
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
}
