package no.uib.inf101.Arkanoid.controller;

import no.uib.inf101.Arkanoid.model.Ball;
import no.uib.inf101.Arkanoid.model.GameState;

public interface ControllableArkanoidModel {


    /**
     * Methode that moves the player on the board.
     * The player can just move sideways, and within 
     * the bounds of the board
     * 
     * @param move number of cols to move the player
     * @return true if the move is possible, false
     *         otherwise.
     */
    void movePlayer(int move);

    void setGameRate(int rate);

    GameState getGameState();

    void setGameState(GameState state);

    void setTimer();


    /**
     * 
     */
    //void moveBall();


    /**
     * returns the state of the game
     */
    //GameState getGameState();


    /**
     * Get the time between each update in 
     * the game (in ms)
     */
    int getTimerDelay();

    /**
     * Define what will happen for each clock tick!
     */
    void clockTick();

    void resetGame();
    
}
