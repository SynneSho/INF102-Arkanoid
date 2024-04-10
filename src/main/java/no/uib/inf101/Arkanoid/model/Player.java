package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.grid.CellPosition;

public class Player {

    CellPosition pos;
    int size;
    Color color;
    char property;
    

    public Player() {
        this.size = 3;
        this.color = Color.decode("#CE2029");
        this.property = '-';
    }


    public Brick addProperty(char property) {
        return null; //Må implementere senere
    }

    public CellPosition getPos() {
        return this.pos;
    }

    public void setPos(CellPosition pos) {
        this.pos = pos;
    }

    public int getSize() {
        return this.size;
    }

    public void changeSize(int num) {
        this.size += num;
    }

    public Color getColor() {
        return this.color;
    }

    public void changeColor(Color color) {
        this.color = color;
    }
}
