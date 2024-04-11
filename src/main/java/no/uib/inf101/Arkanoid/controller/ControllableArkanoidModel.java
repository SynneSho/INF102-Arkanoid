package no.uib.inf101.Arkanoid.controller;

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
    boolean movePlayer(int move);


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
    int moveRate();

    /**
     * Define what will happen for each clock tick!
     */
    void clockTick();
    
}
