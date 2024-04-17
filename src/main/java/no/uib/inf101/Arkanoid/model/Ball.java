package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

public class Ball {

    private Color color;
    int xVelocity;
    int yVelocity;
    Double xPos;
    Double yPos;

    public Ball() {
        this.color = Color.ORANGE;
        this.xVelocity = -1;
        this.yVelocity = -1;
        this.xPos = 480.0;
        this.yPos = 555.0;
    }


    //Kopiert fra chatGPT
    public void moveBall() {
        int screenWidth = 925;
        int screenHeight = 625;
        // Oppdaterer ballens posisjon basert på dens hastighet
        this.xPos += xVelocity;
        this.yPos += yVelocity;
    
        // Sjekk om ballen treffer noen av veggene og endre retning om nødvendig
        if (xPos <= 0 || xPos >= screenWidth) {
            xVelocity = -xVelocity; // Endre retning på x-aksen
            xPos = Math.max(0, Math.min(xPos, screenWidth)); // Begrense xPos innenfor skjermen
        }
        if (yPos <= 0 || yPos >= screenHeight) {
            yVelocity = -yVelocity; // Endre retning på y-aksen
            yPos = Math.max(0, Math.min(yPos, screenHeight)); // Begrense yPos innenfor skjermen
        }
    }
    

    public Color getColor() {
        return this.color;
    }

    public int getxVelocity() {
        return xVelocity;
    }

    public void setxVelocity(int xVelocity) {
        this.xVelocity = xVelocity;
    }

    public int getyVelocity() {
        return yVelocity;
    }

    public void setyVelocity(int yVelocity) {
        this.yVelocity = yVelocity;
    }

    public Double getXPos() {
        return this.xPos;
    }

    public Double getYPos() {
        return this.yPos;
    }
    
    public void reverseVelocity(){
        this.xVelocity *= (-1);
        this.yVelocity *= (-1);
    }   
}