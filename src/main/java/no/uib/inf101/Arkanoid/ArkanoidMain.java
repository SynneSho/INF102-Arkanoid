package no.uib.inf101.Arkanoid;

import javax.swing.JFrame;

import no.uib.inf101.Arkanoid.controller.ArkanoidController;
import no.uib.inf101.Arkanoid.model.ArkanoidBoard;
import no.uib.inf101.Arkanoid.model.ArkanoidModel;
import no.uib.inf101.Arkanoid.model.Ball;
import no.uib.inf101.Arkanoid.model.Player;
import no.uib.inf101.Arkanoid.view.ArkanoidView;

/**
 * The main class for the Arkanoid application.
 * Sets up the game by initializing the model, view, and controller, 
 * and displays the game window.
 */
public class ArkanoidMain {

    public static final String WINDOW_TITLE = "Arkanoid!";
    private static final int BOARD_ROWS = 20;
    private static final int BOARD_COLS = 30;

    public static void main(String[] args) {
        ArkanoidBoard board = new ArkanoidBoard(BOARD_ROWS, BOARD_COLS);
        Player player = new Player();
        Ball ball = new Ball();
        ArkanoidModel model = new ArkanoidModel(board, player, ball);
        ArkanoidView view = new ArkanoidView(model);
        new ArkanoidController(model, view);

        JFrame frame = new JFrame(WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(view);

        // Adapts the size
        frame.pack();
        // The frame can not be resized
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
