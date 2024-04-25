package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.awt.Point;

import no.uib.inf101.grid.GridDimension;

/**
 * Represents the ball used in the Arkanoid game.
 */

public class Ball {

    private Color color;
    private double xVelocity;
    private double yVelocity;
    private double x;
    private double y;
    private int size;

    public Ball() {
        this.color = Color.ORANGE;
        this.xVelocity = -5.5;
        this.yVelocity = -5.5;
        this.x = 0.0;
        this.y = 0.0;
        this.size = 15; 
    }

    /**
     * Initializes the ball's starting position and velocity. 
     * Sets the initial coordinates of the ball and defines its 
     * initial movement direction and speed
     */
    public void setStartPos() {
        this.x = 480;
        this.y = 580;
        this.xVelocity = -5.5;
        this.yVelocity = -5.5;
    }

    /**
     * Updates the ball's position based on its current velocity.
     */
    public void moveBall() {
        this.x += xVelocity;
        this.y += yVelocity;
    }

    /**
     * Reverses the horizontal velocity of the ball.
     */
    public void changeXvelocity() {
        this.xVelocity = -xVelocity;
    }

    /**
     * Reverses the vertical velocity of the ball.
     */
    public void changeYvelocity() {
        this.yVelocity = -yVelocity;
    }

    public double getXv() {
        return this.xVelocity;
    }

    public double getYv() {
        return this.yVelocity;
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

}