package no.uib.inf101.Arkanoid.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import javax.swing.Timer;

import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.Arkanoid.model.CellContent;
import no.uib.inf101.Arkanoid.model.GameState;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.view.Inf101Graphics;


/**
 * Provides the graphical user interface for the Arkanoid game.
 * This class is responsible for drawing the game on the screen.
 * It also draws different gamestates.
 */

public class ArkanoidView extends JPanel {

    private static final int OUTERMARGIN = GameConfig.OUTERMARGIN;
    private static final int CELLMARGIN = GameConfig.CELLMARGIN;
    private static final int PREFEREDSIZE = GameConfig.PREFFEREDSIZE;
    private static final int UPPERMARGIN = GameConfig.UPPERMARGIN;

    private Color backgroundColor = Color.BLACK;

    private ViewableArkanoidModel viewableModel;
    private Dimension defaultSize;
    private Timer timer;
    private Font bodyFont;
    private Font header;

    public ArkanoidView(ViewableArkanoidModel viewableModel) {
        this.viewableModel = viewableModel;
        this.bodyFont = new Font("Georgia", Font.BOLD, 20);
        this.header = new Font("Georgia", Font.BOLD, 50);
        this.defaultSize = getDefaultSize(viewableModel.getDimension());

        this.setBackground(Color.GRAY);
        this.setFocusable(true);
        this.setPreferredSize(defaultSize);

        timer = new Timer(16, e -> repaint());
        timer.start();
    }


    /**
     * Custom painting method for the game view.
     * This method is called by the Swing framework to render the component.
     * It delegates the drawing of the game by calling the {@code drawGame} method.
     *
     * @param g the {@code Graphics} object used for drawing
     */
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


    /**
     * Draws the board game.
     * Calls the {@code drawCells} methode to draw the cells, 
     * bricks and the Player on the board. 
     * Calls the {@code drawBall} to draw the ball.
     * It also checks the game state, and draws the necassary screen.
     *
     * @param graphic2D the {@code Graphics2D} object used for
     *                  drawing the game elements
     */
    private void drawGame(Graphics2D g2) {
        Rectangle2D box = new Rectangle2D.Double(
                OUTERMARGIN,
                UPPERMARGIN,
                this.getWidth() - OUTERMARGIN * 2,
                this.getHeight() - OUTERMARGIN - UPPERMARGIN);
        g2.setColor(backgroundColor);
        g2.fill(box);

        CellPositionToPixelConverter converter = new CellPositionToPixelConverter(
                box, viewableModel.getDimension(), CELLMARGIN);

        drawCells(g2, viewableModel.getTilesOnBoard(), converter);
        drawCells(g2, viewableModel.getBricksOnBoard(), converter);
        drawCells(g2, viewableModel.getTilesOnPlayer(), converter);
        drawBall(g2, viewableModel);
        drawScore(g2, this.getWidth() / 5, UPPERMARGIN - 5);
        drawHighScore(g2, this.getWidth() / 2, UPPERMARGIN - 5);

        if (viewableModel.getGameState() == GameState.START) {
            drawStartScreen(g2);
        }

        if (viewableModel.getGameState() == GameState.PAUSE) {
            drawPauseScreen(g2);
        }

        if (viewableModel.getGameState() == GameState.GAME_OVER) {
            drawGameOverScreen(g2);
        }

    }

    /**
     * Draws the cells on the board, including bricks.
     * Iterates over a set of {@code GridCell<CellContent>} objects 
     * and draws each one at its position on the board.
     *
     * @param graphic2D     the {@code Graphics2D} object used for drawing
     * @param iterableModel the iterable collection of grid cells to be drawn
     * @param converter     a {@code CellPositionToPixelConverter} to convert 
     *                      cell positions to pixel coordinates
     */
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
    // private static void drawBricks(Graphics2D g2, Iterable<GridCell<CellContent>>
    // iterable,
    // CellPositionToPixelConverter converter) {
    // for (GridCell<CellContent> cell :iterable) {
    // CellPosition pos = cell.pos();
    // CellContent content = cell.value();
    // Color color = getCellContentColor(content);
    // Rectangle2D tile = converter.getBoundsForBrick(pos);

    // g2.setColor(color);
    // g2.fill(tile);
    // }
    // }

    private void drawStartScreen(Graphics2D graphic2D) {
        Rectangle2D screen = new Rectangle2D.Double(0, 0, this.getWidth(), this.getHeight());
        graphic2D.setColor(Color.decode("#FED85D"));
        graphic2D.fill(screen);

        graphic2D.setFont(new Font("Algerian", Font.BOLD, 100));
        graphic2D.setColor(Color.decode("#DC143C"));
        String welcome = "Arkanoid!";
        Inf101Graphics.drawCenteredString(graphic2D, welcome, 0, 0, this.getWidth(), this.getHeight());

        graphic2D.setFont(bodyFont);
        String letsPlay = "Press enter to start the game!";
        String pause = "Press p to pause and resume the game";
        Inf101Graphics.drawCenteredString(graphic2D, letsPlay, 0, 0, this.getWidth(), this.getHeight() + 150);
        Inf101Graphics.drawCenteredString(graphic2D, pause, 0, 0, this.getWidth(), this.getHeight() + 200);
    }

    private void drawGameOverScreen(Graphics2D graphic2D) {
        Rectangle2D screen = new Rectangle2D.Double(0, 0, this.getWidth(), this.getHeight());
        graphic2D.setColor(Color.BLACK);
        graphic2D.fill(screen);
        graphic2D.setFont(new Font("Georgia", Font.BOLD, 100));
        graphic2D.setColor(Color.RED);
        String gameOver = "GAME OVER";
        String restart = "Press enter to restart the game";
        String highScore = "HighScore: " + viewableModel.getHighScore();
        Inf101Graphics.drawCenteredString(graphic2D, gameOver, 0, 0, this.getWidth(), this.getHeight());
        graphic2D.setFont(bodyFont);
        graphic2D.setColor(Color.DARK_GRAY);
        Inf101Graphics.drawCenteredString(graphic2D, restart, 0, 0, this.getWidth(), this.getHeight() + 280);
        Inf101Graphics.drawCenteredString(graphic2D, highScore, 0, 0, this.getWidth(), this.getHeight() + 200);
    }

    private void drawPauseScreen(Graphics2D graphic2D) {
        Rectangle2D screen = new Rectangle2D.Double(0, 0, this.getWidth(), this.getHeight());
        graphic2D.setColor(new Color(0, 0, 0, 128));
        graphic2D.fill(screen);
        graphic2D.setFont(header);
        graphic2D.setColor(Color.decode("#DC143C"));
        String gameOver = "Pause";
        String restart = "Press p to restart the game";
        Inf101Graphics.drawCenteredString(graphic2D, gameOver, 0, 0, this.getWidth(), this.getHeight());
        graphic2D.setFont(bodyFont);
        graphic2D.setColor(Color.GRAY);
        Inf101Graphics.drawCenteredString(graphic2D, restart, 0, 0, this.getWidth(), this.getHeight() + 100);
    }


    private static void drawBall(Graphics2D g2, ViewableArkanoidModel model) {
        Double x = model.getBall().getX();
        Double y = model.getBall().getY();

        Ellipse2D ball = new Ellipse2D.Double(x, y, model.getBall().getSize(), model.getBall().getSize());

        g2.setColor(model.getBall().getColor());
        g2.fill(ball);
    }


    /**
     * This methode maps different types of bricks (including player) 
     * to specific colors.
     * 
     * @param content The type of cell content whose color 
     *                is to be retrieved
     * @return        The {@link color} associated with each 
     *                type of CellContent
     */
    private static Color getCellContentColor(CellContent content) {
        switch (content) {
            case PLAYER_BRICK:
                return Color.decode("#DC143C"); // Red
            case BASIC_BRICK:
                return Color.decode("#3CB371"); // Green
            case STRONG_BRICK:
                return Color.decode("#FED85D"); // Yellow
            case STRONGER_BRICK:
                return Color.decode("#1E90FF"); // Blue
            case EXTRA_STRONG_BRICK:
                return Color.decode("#FF69B4"); // Pink
            case EMPTY:
            default:
                return Color.BLACK;
        }

    }

    private void drawScore(Graphics2D g2, int width, int height) {
        String score = "Score: " + viewableModel.getScore();
        g2.setColor(backgroundColor);
        g2.setFont(bodyFont);
        Inf101Graphics.drawCenteredString(g2, score, 0, 0, width, height);
    }

    private void drawHighScore(Graphics2D g2, int width, int height) {
        String score = "HighScore: " + viewableModel.getHighScore();
        g2.setColor(backgroundColor);
        g2.setFont(bodyFont);
        Inf101Graphics.drawCenteredString(g2, score, 0, 0, width, height);
    }

    private static Dimension getDefaultSize(GridDimension gd) {
        int width = (int) (PREFEREDSIZE * gd.cols() + CELLMARGIN * (gd.cols() + 1) + 2 * OUTERMARGIN);
        int height = (int) (PREFEREDSIZE * gd.rows() + CELLMARGIN * (gd.rows() + 1) + OUTERMARGIN) + UPPERMARGIN; //
        return new Dimension(width, height);
    }

}
