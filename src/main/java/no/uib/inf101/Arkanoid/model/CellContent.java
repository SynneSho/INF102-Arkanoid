package no.uib.inf101.Arkanoid.model;

/**
 * Represents the possible Bricks on the Arkanoid board.
 * This enum is used to manage the different type of bricks, 
 * including empty cells on the board, and the players paddle.
 */

public enum CellContent {
    /**
     * Represents a GridCell without a brick
     */
    EMPTY,

    /**
     * Represents a basic brick,
     * a basic brick is destroyd after one hit
     */
    BASIC_BRICK,

    /**
     * Represents a brick that
     * needs an extra hit to
     * be destroyed
     */
    STRONG_BRICK,

    /**
     * Represents a brick that need 
     * two extra hits to be destroyed
     */
    STRONGER_BRICK,

    /**
     * Represents a brick that
     * needs 3 extra hits to be
     * destroyed
     */
    EXTRA_STRONG_BRICK,

    /**
     * Represents the player's brick
     */
    PLAYER_BRICK;
}
