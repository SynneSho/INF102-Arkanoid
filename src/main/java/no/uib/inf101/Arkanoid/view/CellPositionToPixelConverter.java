package no.uib.inf101.Arkanoid.view;

import java.awt.Point;
import java.awt.geom.Rectangle2D;

import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridDimension;

public class CellPositionToPixelConverter {

    private final Rectangle2D box;
    private final GridDimension gd;
    private final double margin;
    //private final double outermargin = GameConfig.OUTERMARGIN;
    private final double cellmargin = GameConfig.CELLMARGIN;
    private final double cellSize = GameConfig.PREFEREDSIZE;
    //private final double uppermargin = GameConfig.UPPERMARGIN;

    public CellPositionToPixelConverter(Rectangle2D box, GridDimension gd, double margin) {
        this.box = box;
        this.gd = gd;
        this.margin = margin;
    }

    // public CellPositionToPixelConverter(GridDimension gd) {
    //     this.gd = gd;
    //     this.box = new Rectangle2D.Double(0,0, (cellSize+cellmargin) * gd.cols(), (cellSize+cellmargin)*gd.rows());
    //     this.margin = cellmargin;
    // }

    public Rectangle2D getBoundsForCell(CellPosition cellPosition) {
        double cellW = (box.getWidth() - margin * gd.cols() - margin) / gd.cols();
        double cellH = (box.getHeight() - margin * gd.rows() - margin) / gd.rows();
        double cellX = box.getX() + margin + (cellW + margin) * cellPosition.col();
        double cellY = box.getY() + margin + (cellH + margin) * cellPosition.row();
        return new Rectangle2D.Double(cellX, cellY, cellW, cellH);
    }

    // public Point getPixelPosition(CellPosition pos) {
    //     double cellW = (box.getWidth() - cellmargin * gd.cols() - cellmargin) / gd.cols();
    //     double cellH = (box.getHeight() - cellmargin * gd.rows() - cellmargin) / gd.rows();
    //     int cellX = (int) (box.getX() + cellmargin + (cellW + cellmargin) * pos.col());
    //     int cellY = (int) (box.getY() + cellmargin + (cellH + cellmargin) * pos.row());
    //     // System.out.println(new Point(cellX, cellY));
    //     // System.out.println(cellW);
    //     return new Point(cellX, cellY);
    // }
}
