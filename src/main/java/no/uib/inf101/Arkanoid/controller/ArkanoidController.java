package no.uib.inf101.Arkanoid.controller;

import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import no.uib.inf101.Arkanoid.model.GameState;
import no.uib.inf101.Arkanoid.view.ArkanoidView;
import no.uib.inf101.grid.GridDimension;

public class ArkanoidController implements KeyListener {

    private ControllableArkanoidModel model;
    private ArkanoidView view;

    public ArkanoidController(ControllableArkanoidModel model, ArkanoidView view) {
        this.model = model;
        this.view = view;
        view.addKeyListener(this);
    }


    @Override
    public void keyPressed(KeyEvent e) {
        // if (model.getGameState() == GameState.PAUSE) {
        //     if (e.getKeyCode() == KeyEvent.VK_SPACE) {
        //         model.setGameState(GameState.ACTIVE_GAME);
        //     }
        // }
        
        if (model.getGameState() == GameState.ACTIVE_GAME) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                model.movePlayer(-1);
            }
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                model.movePlayer(1);
            }
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                model.setGameState(GameState.PAUSE);
            }
        }

        view.repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}


    @Override
    public void keyReleased(KeyEvent e) {}

}
