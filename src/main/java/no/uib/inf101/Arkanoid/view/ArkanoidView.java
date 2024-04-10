package no.uib.inf101.Arkanoid.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.view.CellPositionToPixelConverter;
//import no.uib.inf101.tetris.view.ColorTheme;


public class ArkanoidView extends JPanel {

    private static final int OUTERMARGIN = 5;
    private static final int CELLMARGIN = 1;
    public static final int PREFEREDSIZE = 30;
    private Color gameColor = Color.BLACK;

    private ViewableArkanoidModel viewableModel;
    //private ColorTheme colorTheme;


    public ArkanoidView(ViewableArkanoidModel viewableModel) {
        this.viewableModel = viewableModel;

        //this.colorTheme = new DefaultColorTheme();
        this.setBackground(Color.GRAY);

        /*
        Set's ArkanoidView in focus, meaning
        the component reacts to events (Ex. from keyboard)
        */
        this.setFocusable(true);
        this.setPreferredSize(getDefaultSize(viewableModel.getDimension()));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        drawGame(g2);
    }


    private void drawGame(Graphics2D g2) {
        Rectangle2D box = new Rectangle2D.Double(
            OUTERMARGIN,
            OUTERMARGIN,
            this.getWidth() - OUTERMARGIN * 2,
            this.getHeight() - OUTERMARGIN * 2);
        g2.setColor(gameColor);
        g2.fill(box);

        CellPositionToPixelConverter converter = new CellPositionToPixelConverter(box,
         viewableModel.getDimension(), CELLMARGIN);

        drawCells(g2, viewableModel.getTilesOnBoard(), converter);
        drawCells(g2, viewableModel.getTilesOnBrick(), converter);
    }

    private static void drawCells(Graphics2D g2, Iterable<GridCell<Color>> iterable,
            CellPositionToPixelConverter converter) {
        for (GridCell<Color> cell : iterable) {
            CellPosition pos = cell.pos();
            Color color = cell.value();
            Rectangle2D tile = converter.getBoundsForCell(pos);
        
            g2.setColor(color);
            g2.fill(tile);
        }
    } 
    
    
    private static Dimension getDefaultSize(GridDimension gd) {
        int width = (int) (PREFEREDSIZE * gd.cols() + CELLMARGIN * (gd.cols() + 1) + 2 * OUTERMARGIN);
        int height = (int) (PREFEREDSIZE * gd.rows() + CELLMARGIN * (gd.cols() + 1) + 2 * OUTERMARGIN);
        return new Dimension(width, height);
    }
}
