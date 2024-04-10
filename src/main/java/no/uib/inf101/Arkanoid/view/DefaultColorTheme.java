package no.uib.inf101.Arkanoid.view;

import java.awt.Color;

import no.uib.inf101.tetris.view.ColorTheme;

public class DefaultColorTheme implements ColorTheme{

    @Override
    public Color getCellColor(Character c) {
        Color color = switch(c) {
            case 'r' -> Color.RED;
            case 'p' -> Color.PINK;
            case 'y' -> Color.YELLOW;
            case 'b' -> Color.BLUE;
            case '-' -> Color.BLACK;
            default -> throw new IllegalArgumentException(
                "No available color for '" + c + "'"); 
        };
        
        return color;
    }

    @Override
    public Color getFrameColor() {
        return Color.BLACK;
    }

    @Override
    public Color getBackgroundColor() {
        return null;
    }

    //Color on pop-up windows or screen
    @Override
    public Color getPopUpColor() {
        return new Color(0, 0, 0, 0);
    }
    
}
