package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.grid.CellPosition;

public class Player {

    CellPosition pos;
    int size;
    Color color;
    CellContent content;

    

    public Player(int boardRows, int boardCols) {
        this.size = 3;
        this.color = Color.decode("#CE2029");
        this.content = CellContent.PLAYER_BRICK;
        initializePlayer(boardRows, boardCols);
    }

    private void initializePlayer(int boardRows, int boardCols) {
        this.pos = new CellPosition
            (boardRows - 2, (boardCols / 2) - (this.size / 2));
    }


    /**
     * 
     * @return returns an object CellPosition
     *         that contains the position(row, col)
     *         of the player
     */
    public CellPosition getPos() {
        return this.pos;
    }

    public void setPos(CellPosition pos) {
        this.pos = pos;
    }

    public int getSize() {
        return this.size;
    }

    public void changeSize(int num) {
        this.size += num;
    }

    public CellContent getContent() {
        return this.content;
    }
}
