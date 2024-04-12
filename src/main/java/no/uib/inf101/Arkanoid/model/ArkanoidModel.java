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
        initializePlayer();
        levelOneBricks();
    }

    private void initializePlayer() {
        int size = player.getSize();
        int playersRow = player.getPos().row();
        int playersCol = player.getPos().col();
        for (int i = 0; i < size; i++) {
            CellPosition pos = new CellPosition(playersRow, playersCol + i);
            board.set(pos, player.content);
        }
    }

    private void levelOneBricks() {
        int limitLeftCol = 4;
        int limitRightCol = 25;
        for (GridCell<CellContent> cell : board) {
            if (cell.pos().col() >= limitLeftCol & cell.pos().col() <= limitRightCol) {
                if (cell.pos().row() == 2 || cell.pos().row() == 3) {
                    board.set(cell.pos(), CellContent.BASIC_BRICK);
                }
                else if (cell.pos().row() == 4 || cell.pos().row() == 5) {
                    board.set(cell.pos(), CellContent.STRONG_BRICK);
                }
                else if (cell.pos().row() == 6 || cell.pos().row() == 7) {
                    board.set(cell.pos(), CellContent.STRONGER_BRICK);
                }
                else if (cell.pos().row() == 8 || cell.pos().row() == 9) {
                    board.set(cell.pos(), CellContent.EXTRA_STRONG_BRICK);
                }
            }
        }
    }


    @Override
    public void movePlayer(int move) {
        int newCol = player.pos.col() + move;
        int row = player.pos.row();

         if (legalMove(row, newCol)) {
            removeOldPlayer(player.size);
            player.pos = new CellPosition(row, newCol);
            initializePlayer();
        }
    }
    
    private boolean legalMove(int row, int col) {
        for (int i = 0; i < player.size; i++) {
            CellPosition controllPos = new CellPosition(row, col + i);
            if (!board.positionIsOnGrid(controllPos)) {
                return false;
            }
        }

        return true;  
    }  

        private void removeOldPlayer(int num) {
            for (int i = 0; i < num; i++) {
                CellPosition pos = new CellPosition(player.pos.row(), player.pos.col() + i);
                board.set(pos, CellContent.EMPTY);
            }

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
