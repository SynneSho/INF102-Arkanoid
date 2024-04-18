package no.uib.inf101.Arkanoid.model;


import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.Arkanoid.controller.ControllableArkanoidModel;
import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

import javax.swing.Timer;
import java.awt.Dimension;


public class ArkanoidModel implements ViewableArkanoidModel, ControllableArkanoidModel {

    private ArkanoidBoard board;
    private Player player;
    private Ball ball;
    private GameState gameState;
    private int gameRate;
    private Timer timer;

    public ArkanoidModel(ArkanoidBoard board, Player player, Ball ball) {
        this.board = board;
        this.player = player;
        this.ball = ball;
        this.gameState = GameState.ACTIVE_GAME;
        this.gameRate = 16;
        board.levelOneBricks();
        this.player.startPos(board);
        board.setValueOnCells(player.getPos(), player.getSize(), player.getContent());

        timer = new Timer(gameRate, e -> clockTick());
        setTimer();
    }

    @Override
    public void movePlayer(int move) {
        Player testPlayer = this.player.shiftedBy(move);
        if (legalMove(testPlayer)) {
            board.setValueOnCells(player.getPos(), player.getSize(), CellContent.EMPTY);
            this.player = testPlayer;
            board.setValueOnCells(player.getPos(), player.getSize(), player.getContent());
        }
    }

    public void moveBallOnBoard() {
        int boardWidth = board.getWidth();
        int boardHeight = board.getHeight();
        checkForCollision(boardWidth, boardHeight);
        ball.moveBall();
    }

    private void checkForCollision(int boardWidth, int boardHeight) {
        int margin = GameConfig.OUTERMARGIN;

        if (ball.getX() <= margin) {
            ball.setX(margin);  
            ball.changeXdirection();
        } else if (ball.getX() + ball.getSize() > boardWidth) {
            ball.setX(boardWidth - ball.getSize());  
            ball.changeXdirection();
        }
    
        if (ball.getY() <= margin) {
            ball.setY(margin);  
            ball.changeYdirection();
        } else if (ball.getY() + ball.getSize() >= boardHeight) {
            ball.setY(boardHeight - ball.getSize());
            ball.changeYdirection();
            //this.gameState = GameState.GAME_OVER;
        }
    }
    
    


    private boolean legalMove(Player player) {
        for (GridCell<CellContent> cell : player) {
            if (!board.positionIsOnGrid(cell.pos())) {
                return false;
            }
        }
        return true;
    }
    

    @Override
    public GridDimension getDimension() {
        return board;
    }

    @Override
    public Ball getBall() {
        return this.ball;
    }

    @Override
    public Iterable<GridCell<CellContent>> getTilesOnBoard() {
        return board;
    }

    @Override
    public void clockTick() {
        // Dimension dim = board.getBoardSize(board.rows(), board.cols());
        // Double height = dim.getHeight();
        // Double width = dim.getWidth();
        if (gameState == GameState.ACTIVE_GAME) {
            moveBallOnBoard();
        }
    }

    @Override
    public void setGameRate(int rate) {
        this.gameRate += rate;
    }


    @Override
    public GameState getGameState() {
        return this.gameState;
    }

    @Override
    public void setGameState(GameState state) {
        this.gameState = state;
    }


    @Override
    public int getTimerDelay() {
        return gameRate;
    }

    private void setTimer() {
        if (this.gameState == GameState.ACTIVE_GAME) {
            timer.start();
        }
        if (this.gameState == GameState.PAUSE) {
            timer.stop();
        }
    }
}


