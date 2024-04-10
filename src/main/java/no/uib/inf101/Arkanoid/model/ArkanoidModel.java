package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public class ArkanoidModel implements ViewableArkanoidModel {

    private ArkanoidBoard board;
    private Player player;

    public ArkanoidModel(ArkanoidBoard board, Player player) {
        this.board = board;
        this.player = player;
        setStartPos(player);
    }

    private void setStartPos(Player player) {
        int row = board.rows() - 2;
        int col = board.cols() / 2;
        player.setPos(new CellPosition(row, col));

        placePlayer(player);
    }

    private void placePlayer(Player player) {
        for (int i=0; i<player.getSize(); i++) {
            int row = player.getPos().row();
            int col = player.getPos().col() + i;
            board.set(new CellPosition(row, col), player.getColor());
        }
    }
 


    @Override
    public GridDimension getDimension() {
        return board;
    }

    @Override
    public Iterable<GridCell<Color>> getTilesOnBoard() {
        return board;
    }

    // @Override
    // public Iterable<GridCell<Color>> getTilesOnBrick() {
    //     return brick;
    // }
    
}
