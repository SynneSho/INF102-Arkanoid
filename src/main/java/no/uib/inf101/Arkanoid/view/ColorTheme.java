package no.uib.inf101.Arkanoid.view;

import java.awt.Color;

import no.uib.inf101.Arkanoid.model.CellContent;

/**
 * Defines the color theme for a Arkanoid game.
 * This interface specifies methods for retrieving colors for 
 * elements of the game.
 */
public interface ColorTheme {

    /**
     * Returns the color for a specific cell based on its CellContent.
     *
     * @param color The CellContent representation of the cell's color.
     * @return The {@link Color} object associated 
     *         with the specified character.
     */
    public Color getCellColor(CellContent content);

    /**
     * Returns the color used for the frame of the game board.
     *
     * @return The {@link Color} of the game board frame.
     */
    public Color getFrameColor();

    /**
     * Returns the background color of the game.
     *
     * @return The {@link Color} used for the game background.
     */
    public Color getBackgroundColor();

    /**
     * Returns the color used to display the game-over screen.
     *
     * @return The {@link Color} for the game-over screen.
     */
    public Color getGameOverColor();


    /**
     * Returns the color used to display the start screen.
     *
     * @return The {@link Color} for the start screen.
     */
    public Color getStartColor();

    /**
     * Returns the color used to display the pause screen.
     * 
     * @return The {@link Color} for the pause screen.
     */
    public Color getPauseColor();

    /**
     * Returns the color used to display the ball.
     * 
     * @return The {@link Color} of the ball.
     */
    public Color getBallColor();

}
