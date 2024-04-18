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


    //Dersom flere levels, opprette en klasse level?
    // public void levelOneBricks() {
    //     int limitLeftCol = 4;
    //     int limitRightCol = 25;
    //     for (GridCell<CellContent> cell : this) {
    //         if (cell.pos().col() >= limitLeftCol && cell.pos().col() <= limitRightCol) {
    //             int row = cell.pos().row();
    //             if (row == 2 || row == 6) {
    //                 this.set(cell.pos(), CellContent.BASIC_BRICK);
    //             }
    //             else if (row == 3 || row == 7) {
    //                 this.set(cell.pos(), CellContent.STRONG_BRICK);
    //             }
    //             else if (row == 4 || row == 8) {
    //                 this.set(cell.pos(), CellContent.STRONGER_BRICK);
    //             }
    //             else if (row == 5 || row == 9) {
    //                 this.set(cell.pos(), CellContent.EXTRA_STRONG_BRICK);
    //             }
    //         }
    //     }
    // }

    // public void setValueOnCells(CellPosition startPos, int cells, CellContent content) {
    //     for (int i = 0; i < cells; i++) {
    //         CellPosition pos = new CellPosition(startPos.row(), startPos.col() + i);
    //         set(pos, content);
    //     }
    // } 

    /**
     *  
     * 
     * @return the y-coordinate at the bottom of 
     *         the board
     */
    public int getHeight() {
        int height = (this.rows() * cellSize) + (this.rows() * cellMargin) + outerMargin;
        return height;
    }

    public int getWidth() {
        int width = (this.cols() * cellSize) + (this.cols() * cellMargin) + outerMargin;
        return width;
    }
}
