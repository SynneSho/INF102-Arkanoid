package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

public enum CellContent {
    /**
     * Represents a GridCell without a brick
     */
    EMPTY(0),

    /**
     * Represents a basic brick,
     * with just a color as property
     */
    BASIC_BRICK(10),

    /**
     * Represents a brick that
     * needs an extra hit to
     * be destroyed
     */
    STRONG_BRICK(20),

    /**
     * Represents a brick that need 
     * two extra hits to be destroyed
     */
    STRONGER_BRICK(30),

    /**
     * Represents a brick that
     * needs 3 extra hits to be
     * destroyed
     */
    EXTRA_STRONG_BRICK(40),

    /**
     * Represents the player's brick
     */
    PLAYER_BRICK(0);

    private final int points;

    CellContent(int points) {
        this.points = points;
    }

    int getPoints() {
        return this.points;
    }

}
