package no.uib.inf101.Arkanoid.model;

import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.grid.GridCell;

public class ArkanoidBoard extends Grid<CellContent> {

    private final int outerMargin = GameConfig.OUTERMARGIN;
    private final int cellMargin = GameConfig.CELLMARGIN;
    private final int cellSize = GameConfig.PREFFEREDSIZE;


    public ArkanoidBoard(int rows, int cols) {
        super(rows, cols, CellContent.EMPTY);
    }


    /**
     *  
     * @return the y-coordinate at the bottom of 
     *         the board
     */
    public int getHeight() {
        int height = (this.rows() * cellSize) + (this.rows() * cellMargin) + outerMargin;
        return height;
    }

    /**
     *  
     * @return the x-coordinate at the bottom of 
     *         the board
     */
    public int getWidth() {
        int width = (this.cols() * cellSize) + (this.cols() * cellMargin) + outerMargin;
        return width;
    }

    public int getCellSize() {
        return this.cellSize;
    }

    public int getCellMargin() {
        return this.cellMargin;
    }

    public int getOuterMargin() {
        return this.outerMargin;
    }
}

