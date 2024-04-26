package no.uib.inf101.Arkanoid.model;

/**
 * Represents the ball used in the Arkanoid game.
 */

public class Ball {

    private double xVelocity;
    private double yVelocity;
    private double x;
    private double y;
    private int size;

    public Ball() {
        this.xVelocity = -5.5;
        this.yVelocity = -5.5;
        this.x = 0.0;
        this.y = 0.0;
        this.size = 15; 
    }

    /**
     * Initializes the ball's starting position and velocity. 
     * Sets the initial coordinates of the ball and defines its 
     * initial movement, direction and speed
     */
    public void setStartPos() {
        this.x = 480;
        this.y = 580;
        this.xVelocity = -6.0;
        this.yVelocity = -6.0;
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

    /**
     * Set's both xVelocity and yVelocity to the given 
     * number
     * 
     * @param v The new velocity for X and Y
     */
    public void setVelocity(int v) {
        this.xVelocity = v;
        this.yVelocity = v;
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

    public int getSize() {
        return this.size;
    }

}