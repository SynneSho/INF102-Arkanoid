package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

public class Ball {

    Color color;
    int xVelocity;
    int yVelocity;
    char attribute;

    public Ball() {
        this.color = Color.CYAN;
        this.xVelocity = 1000;
        this.yVelocity = 1000;
        this.attribute = '-';
    }

    public Color getColor() {
        return this.color;
    }
    
}