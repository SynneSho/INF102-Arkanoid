package no.uib.inf101.Arkanoid.controller;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Timer;

import no.uib.inf101.Arkanoid.view.ArkanoidView;

public class ArkanoidController implements KeyListener{

    private ControllableArkanoidModel model;
    private ArkanoidView view;
    private Timer timer;

    public ArkanoidController(ControllableArkanoidModel model, ArkanoidView view) {
        this.model = model;
        this.view = view;

        view.addKeyListener(this);

        this.timer = new Timer(model.moveRate(), this::clockTick);
        timer.start();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // if (model.getGameState() == GameState.GAME_OVER)
        //     return;

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            model.movePlayer(-1);
        }
        else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            model.movePlayer(1);
        }

        view.repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}


    @Override
    public void keyReleased(KeyEvent e) {}


    public void clockTick (ActionEvent e) {
        //if (this.model.getGameState() == GameState.ACTIVE_GAME) {
        this.model.clockTick();
        this.view.repaint();
    }
    
}
