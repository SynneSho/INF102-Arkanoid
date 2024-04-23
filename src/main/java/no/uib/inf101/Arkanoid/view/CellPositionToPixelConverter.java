package no.uib.inf101.Arkanoid.view;

import java.awt.geom.Rectangle2D;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridDimension;


/**
* Converts cell positions within a grid to pixel coordinates for drawing.
* This class is responsible for calculating the pixel bounds of cells within a grid
* based on the grid's dimensions and a defined margin between cells.
*/
public class CellPositionToPixelConverter {

    private Rectangle2D box; 
    private GridDimension gridDimension; 
    private double margin; 

    /**
    * Constructs a converter for translating cell positions to pixel coordinates.
    *
    * @param box The drawing area within which the grid should be drawn.
    * @param gridDimension The dimensions of the grid.
    * @param margin The margin between cells in the grid.
    */
    public CellPositionToPixelConverter(Rectangle2D box, GridDimension gridDimension, double margin) {
        this.box = box;
        this.gridDimension = gridDimension;
        this.margin = margin;
    }

    
        /**
    * Calculates the pixel bounds of a cell within the grid.
    *
    * @param cp The position of the cell within the grid for which to calculate pixel bounds.
    * @return A {@link Rectangle2D} object with the pixel coordinates and dimensions of the specified cell.
    */
    public Rectangle2D getBoundsForCell(CellPosition cp) {
        double cellWidth = ((box.getWidth() - margin * gridDimension.cols() - margin) / gridDimension.cols());
        double cellHeight = ((box.getHeight() - margin * gridDimension.rows() - margin) / gridDimension.rows());
        double cellX = (box.getX() + margin + ((cellWidth + margin) * cp.col()));
        double cellY = (box.getY()) + margin + ((cellHeight + margin) * cp.row());

        return new Rectangle2D.Double(cellX, cellY, cellWidth, cellHeight);
    }

    public Rectangle2D getBoundsForBrick(CellPosition cp) {
        double cellWidth = ((box.getWidth() - margin * gridDimension.cols() - margin) / gridDimension.cols()) * 2;
        double cellHeight = ((box.getHeight() - margin * gridDimension.rows() - margin) / gridDimension.rows());
        double cellX = (box.getX() + margin + ((cellWidth + margin) * cp.col()));
        double cellY = (box.getY()) + margin + ((cellHeight + margin) * cp.row());

        return new Rectangle2D.Double(cellX, cellY, cellWidth, cellHeight);
    }
}

//This class is copied from Tetris, and then modified.
