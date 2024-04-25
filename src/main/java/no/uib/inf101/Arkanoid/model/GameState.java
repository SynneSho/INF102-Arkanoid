package no.uib.inf101.Arkanoid.model;

/**
 * Represents the possible states of an Arkanoid game.
 * This enum is used to manage the current state of the game.
 */
public enum GameState {
    /**
     * The game is active and playable.
     * The ballmoves and the player can be moved
     */
    ACTIVE_GAME,

    /**
     * The game is over, indicating that no more moves can be made
     * and the ball stops moving.
     * This state is reached when the ball falls out of the boardgame.
     */
    GAME_OVER,

    /**
     * The initial state of the game when it first starts.
     * This state is used to indicate that the game is ready to begin.
     * From here, the game can transition to ACTIVE_GAME.
     */
    START,

    /**
     * The game is paused.
     * The pause state allows players to stop the game action 
     * temporarily without exiting the game, the game can be resumed 
     * by transitioning back to the ACTIVE_GAME state.
     */
    PAUSE;
}
