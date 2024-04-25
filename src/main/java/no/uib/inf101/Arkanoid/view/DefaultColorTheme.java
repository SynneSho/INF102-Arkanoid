package no.uib.inf101.Arkanoid.view;

import java.awt.Color;

import no.uib.inf101.Arkanoid.model.CellContent;

public class DefaultColorTheme implements ColorTheme {

    /**
     * This methode maps different types of bricks (including player)
     * to specific colors.
     * 
     * @param content The type of cell content whose color
     *                is to be retrieved
     * @return        The {@link color} associated with each
     *                type of CellContent
     */
    @Override
    public Color getCellColor(CellContent content) {
        switch (content) {
            case PLAYER_BRICK:
                return Color.decode("#DC143C"); // Red
            case BASIC_BRICK:
                return Color.decode("#3CB371"); // Green
            case STRONG_BRICK:
                return Color.decode("#FED85D"); // Yellow
            case STRONGER_BRICK:
                return Color.decode("#1E90FF"); // Blue
            case EXTRA_STRONG_BRICK:
                return Color.decode("#FF69B4"); // Pink
            case EMPTY:
            default:
                return Color.BLACK;
        }
    }

    @Override
    public Color getFrameColor() {
        return Color.GRAY;
    }

    @Override
    public Color getBackgroundColor() {
        return Color.BLACK;
    }

    @Override
    public Color getGameOverColor() {
        return Color.BLACK;
    }

    @Override
    public Color getStartColor() {
        return Color.decode("#FED85D");
    }

    @Override
    public Color getPauseColor() {
        return new Color(0, 0, 0, 128);
    }

    @Override
    public Color getBallColor() {
        return Color.ORANGE;
    }

}
