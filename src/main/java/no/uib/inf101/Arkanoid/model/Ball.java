package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

public class Ball {

    private Color color;
    private double xVelocity;
    private double yVelocity;
    private double x;
    private double y;
    private int size;

    public Ball() {
        this.color = Color.ORANGE;
        this.xVelocity = -5.0;
        this.yVelocity = -5.0;
        this.x = 480.0;
        this.y = 555.0;
        this.size = 15;
    }

    public void setStartPos() {
        this.x = 480.0;
        this.y = 555.0;
    }

    public void changeXvelocity() {
        this.xVelocity = -xVelocity;
    }

    public void changeYvelocity() {
        this.yVelocity = -yVelocity;
    }

    public void moveBall() {
        this.x += xVelocity;
        this.y += yVelocity;
    }


    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public Color getColor() {
        return this.color;
    }

    public int getSize() {
        return this.size;
    }

    public double getXv() {
        return this.xVelocity;
    }

    public double getYv() {
        return this.yVelocity;
    }

    public void setXv(int num) {
        this.xVelocity += num;
    }

    public void setYv(int num) {
        this.yVelocity += num;
    }
}