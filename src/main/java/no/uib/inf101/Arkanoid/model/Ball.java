package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.grid.CellPosition;

public class Ball {

    private Color color;
    Double xDirection;
    Double yDirection;
    Double x;
    Double y;

    public Ball() {
        this.color = Color.ORANGE;
        this.xDirection = -4.0;
        this.yDirection = -4.0;
        this.x = 480.0;
        this.y = 555.0;
    }


    //Kopiert fra chatGPT
    public void moveBall(Double boardWidth, Double boardHeight) {
        // Oppdaterer ballens posisjon basert på dens hastighet
        this.x += xDirection;
        this.y += yDirection;
    
        // Sjekk om ballen treffer noen av veggene og endre retning om nødvendig
        if (x <= 0 || x >= boardWidth) {
            xDirection = -xDirection; // Endre retning på x-aksen
            x = Math.max(0, Math.min(x, boardWidth)); // Begrense x innenfor skjermen
        }
        if (y <= 0 || y >= boardHeight) {
            yDirection = -yDirection; // Endre retning på y-aksen
            y = Math.max(0, Math.min(y, boardHeight)); // Begrense y innenfor skjermen
        }
    }

    public Double getxVelocity() {
        return xDirection;
    }

    public void setxVelocity(Double xDirection) {
        this.xDirection = xDirection;
    }

    public Double getyVelocity() {
        return yDirection;
    }

    public void setyVelocity(Double yDirection) {
        this.yDirection = yDirection;
    }

    public Double getXPos() {
        return this.x;
    }

    public Double getYPos() {
        return this.y;
    }
    
    public void reverseVelocity(){
        this.xDirection *= (-1);
        this.yDirection *= (-1);
    }   

    public Color getColor() {
        return this.color;
    }
}