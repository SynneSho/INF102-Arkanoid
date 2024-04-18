package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.grid.CellPosition;

public class Ball {

    private Color color;
    private double xDirection;
    private double yDirection;
    private double x;
    private double y;
    private int size;

    public Ball() {
        this.color = Color.ORANGE;
        this.xDirection = -6.0;
        this.yDirection = -6.0;
        this.x = 480.0;
        this.y = 555.0;
        this.size = 15;
    }

    public void changeXdirection() {
        this.xDirection = -xDirection;
        //x = Math.max(0, Math.min(x, boardWidth)); // Begrense x innenfor brettet
    }

    public void changeYdirection() {
        this.yDirection = -yDirection;
        //y = Math.max(0, Math.min(y, boardHeight)); // Begrense y innenfor brettet
    }

    public void moveBall() {
        this.x += xDirection;
        this.y += yDirection;
    }


    // //Kopiert fra chatGPT
    public void moveBall(int boardWidth, int boardHeight) {
        // Sjekk om ballen treffer noen av veggene og endre retning om nødvendig
        if (x <= 0 || x > boardWidth) {
            xDirection = -xDirection; // Endre retning på x-aksen
            x = Math.max(0, Math.min(x, boardWidth)); // Begrense x innenfor brettet
        }
        if (y <= 0 || y >= boardHeight) {
            yDirection = -yDirection; // Endre retning på y-aksen
            y = Math.max(0, Math.min(y, boardHeight)); // Begrense y innenfor brettet
        }

        // Oppdaterer ballens posisjon basert på dens hastighet
        this.x += xDirection;
        this.y += yDirection;
    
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