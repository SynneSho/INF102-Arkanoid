package no.uib.inf101.Arkanoid.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import no.uib.inf101.Arkanoid.model.GameState;
import no.uib.inf101.Arkanoid.view.ArkanoidView;


/**
 * Controls the game logic of the Arkanoid project in response to user input.
 */
public class ArkanoidController implements KeyListener {

    private ControllableArkanoidModel model;
    private ArkanoidView view;

    /**
     * Initializes the controller with a model and a view for the Arkanoid game.
     *
     * @param model the game model that can be controlled
     *              through user input
     * @param view  the view component that displays the game
     *              state
     */
    public ArkanoidController(ControllableArkanoidModel model, ArkanoidView view) {
        this.model = model;
        this.view = view;
        this.view.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (model.getGameState() == GameState.START) {
            if (e.getKeyCode() == KeyEvent.VK_H) {
                model.changeVelocity(-8);
            }
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                model.setGameState(GameState.ACTIVE_GAME);
                model.setTimer();
            }
        }
        if (model.getGameState() == GameState.PAUSE) {
            if (e.getKeyCode() == KeyEvent.VK_P) {
                model.setGameState(GameState.ACTIVE_GAME);
            }
        }
        else if (model.getGameState() == GameState.ACTIVE_GAME) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                model.movePlayer(-1);
            }
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                model.movePlayer(1);
            }
            if (e.getKeyCode() == KeyEvent.VK_P) {
                model.setGameState(GameState.PAUSE);
            }
        }

        else if (model.getGameState() == GameState.GAME_OVER) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                model.resetGame();
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

}
