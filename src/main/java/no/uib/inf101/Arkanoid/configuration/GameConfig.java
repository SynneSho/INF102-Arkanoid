package no.uib.inf101.Arkanoid.configuration;

import java.awt.Dimension;

import no.uib.inf101.grid.GridDimension;

public class GameConfig {
    public static final double PREFEREDSIZE = 30;
    public static final double OUTERMARGIN = 5;
    public static final double UPPERMARGIN = 40;
    public static final double CELLMARGIN = 1;
    public static final double BRICKWIDTH = 30;


    public static Dimension getDefaultSize(GridDimension gd) {
        int width = (int) (PREFEREDSIZE * gd.cols() + CELLMARGIN * (gd.cols() + 1) + 2 * OUTERMARGIN);
        int height = (int) ((PREFEREDSIZE * gd.rows() + CELLMARGIN * (gd.rows() + 1) + OUTERMARGIN) + UPPERMARGIN);
        return new Dimension(width, height);
    }
}
