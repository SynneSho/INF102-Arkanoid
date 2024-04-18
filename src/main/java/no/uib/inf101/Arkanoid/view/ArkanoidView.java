package no.uib.inf101.Arkanoid.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import javax.swing.Timer;

import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.Arkanoid.model.CellContent;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;


public class ArkanoidView extends JPanel {

    private static final int OUTERMARGIN = GameConfig.OUTERMARGIN;
    private static final int CELLMARGIN = GameConfig.CELLMARGIN;
    public static final int PREFEREDSIZE = GameConfig.PREFFEREDSIZE;
    private Color backgroundColor = Color.DARK_GRAY;

    private ViewableArkanoidModel viewableModel;
    private Dimension defaultSize;
    private Timer timer;


    public ArkanoidView(ViewableArkanoidModel viewableModel) {
        this.viewableModel = viewableModel;
        this.defaultSize = getDefaultSize(viewableModel.getDimension());
        
        this.setBackground(backgroundColor);

        /*
        Set's ArkanoidView in focus, meaning
        the component reacts to events (Ex. from keyboard)
        */
        this.setFocusable(true);
        this.setPreferredSize(defaultSize);

        timer = new Timer(16, e -> repaint());
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        /*
         * Copied from:
         * https://stackoverflow.com/questions/13022754/java-bouncing-ball
         */
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawGame(g2);
    }


    private void drawGame(Graphics2D g2) {
        Rectangle2D box = new Rectangle2D.Double(
            OUTERMARGIN,
            OUTERMARGIN,
            this.getWidth() - OUTERMARGIN * 2,
            this.getHeight() - OUTERMARGIN * 2);
        g2.setColor(backgroundColor);
        g2.fill(box);

        CellPositionToPixelConverter converter = new CellPositionToPixelConverter(box,
         viewableModel.getDimension(), CELLMARGIN);

        drawCells(g2, viewableModel.getTilesOnBoard(), converter);
        drawCells(g2, viewableModel.getBricksOnBoard(), converter);
        drawCells(g2, viewableModel.getTilesOnPlayer(), converter);
        drawBall(g2, viewableModel);
    }

    private static void drawCells(Graphics2D g2, Iterable<GridCell<CellContent>> iterableModel,
            CellPositionToPixelConverter converter) {
        for (GridCell<CellContent> cell : iterableModel) {
            CellPosition pos = cell.pos();
            CellContent content = cell.value();
            Color color = getCellContentColor(content);
            Rectangle2D tile = converter.getBoundsForCell(pos);
        
            g2.setColor(color);
            g2.fill(tile);
        }
    } 

    private static void drawBall(Graphics2D g2, ViewableArkanoidModel model) {
        Double x = model.getBall().getX();
        Double y = model.getBall().getY();
        
        Ellipse2D ball = new Ellipse2D.Double
            (x,y, model.getBall().getSize(), model.getBall().getSize());


        g2.setColor(model.getBall().getColor());
        g2.fill(ball);
    }



    private static Color getCellContentColor(CellContent content) {
        switch (content) {
            case PLAYER_BRICK:
                return Color.decode("#DC143C"); //Red
            case BASIC_BRICK:
                return Color.decode("#3CB371"); //Green
            case STRONG_BRICK:
                return Color.decode("#FED85D"); //Yellow
            case STRONGER_BRICK:
                return Color.decode("#1E90FF"); //Blue
            case EXTRA_STRONG_BRICK:
                return Color.decode("#FF69B4"); //Pink
            case EMPTY:
            default:
                return Color.BLACK;
        }

    }
    
    
    public static Dimension getDefaultSize(GridDimension gd) {
        int width = (int) (PREFEREDSIZE * gd.cols() + CELLMARGIN * (gd.cols() + 1) + 2 * OUTERMARGIN);
        int height = (int) (PREFEREDSIZE * gd.rows() + CELLMARGIN * (gd.rows() + 1) + 2 * OUTERMARGIN);
        return new Dimension(width, height);
    }

}
