package no.uib.inf101.Arkanoid.model;

import java.util.Iterator;

import no.uib.inf101.Arkanoid.controller.ControllableArkanoidModel;
import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.model.GameState;

public class ArkanoidModel implements ViewableArkanoidModel, ControllableArkanoidModel {

    private ArkanoidBoard board;
    private Player player;
    private GameState gameState;

    public ArkanoidModel(ArkanoidBoard board, Player player) {
        this.board = board;
        this.player = player;
        this.gameState = GameState.ACTIVE_GAME;
        activatePlayer();
        levelOneBricks();
    }

    private void activatePlayer() {
        int size = player.getSize();
        int playersRow = player.getPos().row();
        int playersCol = player.getPos().col();
        for (int i = 0; i < size; i++) {
            CellPosition pos = new CellPosition(playersRow, playersCol + i);
            board.set(pos, player.content);
        }
    }

    private void levelOneBricks() {
        int startRow = 3;
        for (GridCell<CellContent> cell : board) {
            //logikk for å plassere brikkene
    }


    @Override
    public boolean movePlayer(int move) {
        int newCol = player.getPos().col() + move;
        int row = player.getPos().row();
        int controllCol = player.getPos().col() + player.getSize()-1;
        CellPosition controllPos = new CellPosition(row, controllCol);
        CellPosition newPos = new CellPosition(row, newCol);

        if (board.positionIsOnGrid(newPos) & board.positionIsOnGrid(controllPos)) {
            player.setPos(newPos);
            board.set(newPos, player.getContent());
            
            return true;
        }
        return false;
    } 


    @Override
    public GridDimension getDimension() {
        return board;
    }

    @Override
    public Iterable<GridCell<CellContent>> getTilesOnBoard() {
        return board;
    }

    @Override
    public int moveRate() {
        return 1000;
    }

    //Implement what will happen each clockTick.
    @Override
    public void clockTick() {

    }

}
