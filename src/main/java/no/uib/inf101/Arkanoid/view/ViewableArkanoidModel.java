package no.uib.inf101.Arkanoid.view;


import no.uib.inf101.Arkanoid.model.Ball;
import no.uib.inf101.Arkanoid.model.CellContent;
import no.uib.inf101.Arkanoid.model.GameState;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public interface ViewableArkanoidModel  {
    
    /**
     * The number og rows and columns on the board
     * 
     * @return an object of type GridDimension
     */
    GridDimension getDimension();

    /**
     * An object that returns all positions on the board 
     * with their values
     * @return an iterable object
     */
    Iterable<GridCell<CellContent>> getTilesOnBoard();

    /**
     * Returns the ball of the viewableModel
     * 
     * @return an object Ball
     */
    Ball getBall();

    int getScore();

    int getHighScore();

    GameState getGameState();


    /**
     * An object that returns all positions on the brick 
     * with their values
     * @return an iterable object
     */
    Iterable<GridCell<CellContent>> getBricksOnBoard();


    /**
     * An object that returns all positions on the player 
     * with their values
     * @return an iterable object
     */
    Iterable<GridCell<CellContent>> getTilesOnPlayer();



    /**
     * An object that returns all positions on the brick 
     * with their values
     * @return an iterable object
     */
    // Iterable<GridCell<Color>> getTilesOnBrick();

    //int clockTick();

     
}
