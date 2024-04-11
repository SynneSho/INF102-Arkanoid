package no.uib.inf101.Arkanoid;

import java.awt.Color;

import javax.swing.JFrame;

import no.uib.inf101.Arkanoid.controller.ArkanoidController;
import no.uib.inf101.Arkanoid.controller.ControllableArkanoidModel;
import no.uib.inf101.Arkanoid.model.ArkanoidBoard;
import no.uib.inf101.Arkanoid.model.ArkanoidModel;
import no.uib.inf101.Arkanoid.model.Brick;
import no.uib.inf101.Arkanoid.model.Player;
import no.uib.inf101.Arkanoid.view.ArkanoidView;
import no.uib.inf101.grid.CellPosition;

public class ArkanoidMain {

    public static final String WINDOW_TITLE = "Arkanoid!";

    public static void main(String[] args) {
        ArkanoidBoard board = new ArkanoidBoard(20, 30);
        Player player = new Player(20, 30);
        ArkanoidModel model = new ArkanoidModel(board, player);
        ArkanoidView view = new ArkanoidView(model);
        new ArkanoidController(model, view);

        JFrame frame = new JFrame(WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setContentPane(view);

        //Adapts the size
        frame.pack();
        frame.setVisible(true);
    }
}
