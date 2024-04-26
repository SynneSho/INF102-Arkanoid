package no.uib.inf101.Arkanoid.model;

import java.util.ArrayList;
import java.util.Iterator;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

/**
 * Represents the Player (paddle) used in the arkanoid game.
 */
public class Player implements Iterable<GridCell<CellContent>> {

    private CellPosition pos;
    private int size;
    private final CellContent content;

    /**
     * Constructs a new Player. This player is initialized with a
     * default size of 3 cells. The player is assigned the PLAYER_BRICK
     * type, which represents the player-controlled paddle in the game.
     */
    public Player() {
        this.pos = new CellPosition(0, 0);
        this.size = 3;
        this.content = CellContent.PLAYER_BRICK;
    }

    /**
     * Creates a new Player with the given size and position.
     * The player is assigned the PLAYER_BRICK type, which represents
     * the player-controlled paddle in the game.
     * 
     * @param size The size of the Player
     * @param pos  The position of the Player
     */
    private Player(int size, CellPosition pos) {
        this.size = size;
        this.pos = pos;
        this.content = CellContent.PLAYER_BRICK;
    }

    /**
     * Creates a new {@code Player} with a position shifted by
     * the specified number of columns.
     * 
     * @param move the number of columns to shift the player's position
     *             negative values move the player left
     *             positive values move the player right
     * @return a new {@code Player} with the updated position
     */
    public Player shiftedBy(int move) {
        CellPosition newPos = new CellPosition(
            this.pos.row(), this.pos.col() + move);
        return new Player(this.size, newPos);
    }

    /**
     * Sets the initial position of the player on the game board.
     * 
     * @param gd {@link GridDimension} the number of rows and
     *           columns of the game board
     */
    public void startPos(GridDimension gd) {
        int newRow = gd.rows() - 2;
        int newCol = (gd.cols() / 2) - (this.size / 2);
        this.pos = new CellPosition(newRow, newCol);
    }

    public CellPosition getPos() {
        return this.pos;
    }

    public CellContent getContent() {
        return this.content;
    }

    public int getSize() {
        return this.size;
    }

    @Override
    public Iterator<GridCell<CellContent>> iterator() {
        ArrayList<GridCell<CellContent>> list = new ArrayList<>();
        int row = this.pos.row();
        int col = this.pos.col();
        for (int i = 0; i < this.size; i++) {
            list.add(new GridCell<CellContent>(new CellPosition(row, col + i), this.content));
        }
        return list.iterator();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((pos == null) ? 0 : pos.hashCode());
        result = prime * result + size;
        result = prime * result + ((content == null) ? 0 : content.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Player other = (Player) obj;
        if (pos == null) {
            if (other.pos != null)
                return false;
        } else if (!pos.equals(other.pos))
            return false;
        if (size != other.size)
            return false;
        if (content != other.content)
            return false;
        return true;
    }


}
