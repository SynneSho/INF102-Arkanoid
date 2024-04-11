package no.uib.inf101.Arkanoid.view;

import java.awt.Color;

import no.uib.inf101.Arkanoid.model.CellContent;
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
     * An object that returns all positions on the brick 
     * with their values
     * @return an iterable object
     */
    // Iterable<GridCell<Color>> getTilesOnBrick();

     
}
