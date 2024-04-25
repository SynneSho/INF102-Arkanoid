package no.uib.inf101.Arkanoid.view;

import no.uib.inf101.Arkanoid.model.Ball;
import no.uib.inf101.Arkanoid.model.CellContent;
import no.uib.inf101.Arkanoid.model.GameState;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public interface ViewableArkanoidModel {

    /**
     * The number og rows and columns on the board
     * 
     * @return an object of type GridDimension
     */
    GridDimension getDimension();

    /**
     * An object that returns all cell and their positions
     * on the board, with their values
     * 
     * @return an iterable object
     */
    Iterable<GridCell<CellContent>> getTilesOnBoard();

    /**
     * Returns the ball of the viewableModel
     * 
     * @return an object Ball
     */
    Ball getBall();

    /**
     * Retrieves the score of the active game
     * 
     * @return the score of the current game as an integer
     */
    int getScore();

    /**
     * Retrieves the highest score achieved in the current game session.
     *
     * @return the highest score as an integer
     */
    int getHighScore();

    /**
     * Retrieves the current state of the game.
     *
     * @return the current GameState enumeration value representing 
     *         the state of thevgame
     */
    GameState getGameState();

    /**
     * An object that returns all cells on the brick and their 
     * position and values with their values
     * 
     * @return an iterable object
     */
    Iterable<GridCell<CellContent>> getBricksOnBoard();

    /**
     * An object that returns all positions on the player
     * with their values
     * 
     * @return an iterable object
     */
    Iterable<GridCell<CellContent>> getTilesOnPlayer();

}
