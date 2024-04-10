package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

public enum ArkanoidColors {
    
    RED(Color.decode("#CB4154")), //Red
    GREEN(Color.decode("#50C878")), //Green
    YELLOW(Color.decode("#FED85D")), //Yellow
    PINK(Color.PINK), 
    BLUE(Color.decode("#56A0D3")), //Blue 
    PURPLE(Color.decode("#8806CE")), //Purple 
    DARKBLUE(Color.decode("#77B5FE")), //DarkBlue 
    ORANGE(Color.decode("#FF9933")); //Orange
    
    private final Color color;

    ArkanoidColors(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }

    public Color randomColor() {
        return null;
    }




    
    
}
