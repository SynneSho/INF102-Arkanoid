package no.uib.inf101.Arkanoid.model;

import java.awt.Point;

import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;


/**
 * Represents the game board for an Arkanoid game.
 * This class extends a generic Grid class.
 */
public class ArkanoidBoard extends Grid<CellContent> {

    private final double outerMargin = GameConfig.OUTERMARGIN;
    private final double cellMargin = GameConfig.CELLMARGIN;
    private final double cellSize = GameConfig.PREFEREDSIZE;
    private final double upperMargin = GameConfig.UPPERMARGIN;



    /**
     * Constructs a new ArkanoidBoard with the specified dimensions.
     * Initializes all positions on the grid to {@link CellContent.EMPTY}
     *
     * @param rows the number of rows on the board
     * @param cols the number of columns on the board
     */
    public ArkanoidBoard(int rows, int cols) {
        super(rows, cols, CellContent.EMPTY);
    }

    public double getCellSize() {
        return this.cellSize;
    }

    public double getCellMargin() {
        return this.cellMargin;
    }

    public double getOuterMargin() {
        return this.outerMargin;
    }

    public double getUpperMargin() {
        return this.upperMargin;
    }


    /**
     * Converts a {@link CellPosition} to a pixel position.
     * This methode calculates the pixel coordinates of the top-left 
     * corner of the cell. 
     * 
     * @param  pos the cell position 
     * @return a {@link Point} object containing the x and y 
     *         coordinates in pixels
     */
    public Point getPixelPosition(CellPosition pos) {
        int row = pos.row();
        int col = pos.col();
        int x = (int) (outerMargin + col * (cellSize + cellMargin));
        int y = (int) (upperMargin + row * (cellSize + cellMargin));
        return new Point(x,y);
    }


        // CellPositionToPixelConverter converter = new CellPositionToPixelConverter(this);
        // return converter.getPixelPosition(pos);


}

