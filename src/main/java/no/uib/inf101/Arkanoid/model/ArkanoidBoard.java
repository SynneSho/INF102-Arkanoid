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

    private final int outerMargin = GameConfig.OUTERMARGIN;
    private final int cellMargin = GameConfig.CELLMARGIN;
    private final int cellHeight = GameConfig.PREFFEREDSIZE;
    private final int cellWidth = GameConfig.BRICKWIDTH;
    private final int upperMargin = GameConfig.UPPERMARGIN;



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

    public int getCellHeight() {
        return this.cellHeight;
    }

    public int getCellWidth() {
        return this.cellWidth;
    }

    public int getCellMargin() {
        return this.cellMargin;
    }

    public int getOuterMargin() {
        return this.outerMargin;
    }

    public int getUpperMargin() {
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
        int x = outerMargin + col * (cellHeight + cellMargin);
        int y = upperMargin + row * (cellHeight + cellMargin);
        return new Point(x,y);
    }

}

