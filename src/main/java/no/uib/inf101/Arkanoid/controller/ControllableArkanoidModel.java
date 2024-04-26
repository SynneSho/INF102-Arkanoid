package no.uib.inf101.Arkanoid.controller;

import no.uib.inf101.Arkanoid.model.GameState;

/**
 * Defines the operations that can controll the Arkanoid game model.
 */

public interface ControllableArkanoidModel {

    /**
     * Moves the player horizontally on the board, 
     * within the bounds of the board
     * 
     * @param move number of columns to move the player
     *             positive values move the player to the right,
     *             negative values move the player to the left.
     */
    void movePlayer(int move);

    /**
     * Retrieves the current state of the game
     * 
     * @return the current {@link GameState}
     */
    GameState getGameState();

    /**
     * Sets a new game state
     * 
     * @param state the new state to be set.
     */
    void setGameState(GameState state);


    /**
     * Progresses the game state forward by a single tick. Called by a timer
     * to simulate the progression of time within the game, causing the ball to
     * move continously.
     */
    void clockTick();

    /**
     * Reset the game to initial state, called when restarting
     * the game.
     */
    void resetGame();

    /**
     * Controls the timer based on the games current state.
     * Starts the timer when the game is active, otherwise it stops
     * the timer.
     */
    void setTimer();

    /**
     * Changes the velocity on both xVelocity
     * and yVelocity
     * 
     * @param v the new velocity
     */
    void changeVelocity(int v);

}
