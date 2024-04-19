package no.uib.inf101.Arkanoid.model;

import java.awt.Point;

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

    public int getCellSize() {
        return this.cellSize;
    }

    public int getCellMargin() {
        return this.cellMargin;
    }

    public int getOuterMargin() {
        return this.outerMargin;
    }

    public Point getPixelPosition(CellPosition pos) {
        int row = pos.row();
        int col = pos.col();
        int x = outerMargin + col * (cellSize + cellMargin);
        int y = outerMargin + row * (cellSize + cellMargin);
        return new Point(x,y);
    }
}

