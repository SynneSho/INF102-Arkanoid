package no.uib.inf101.Arkanoid.model;

public enum GameState {
    /**
     * The game is active and playable.
     * The ballmoves and the player
     * can be moved
     */
    ACTIVE_GAME,

    /**
     * The game is over.
     * This state is reached when the ball falls out 
     * of the boardgame
     */
    GAME_OVER,


    /**
     * Runs level one board
     */
    LEVEL_1,

    START,
    
    
    PAUSE;
}
