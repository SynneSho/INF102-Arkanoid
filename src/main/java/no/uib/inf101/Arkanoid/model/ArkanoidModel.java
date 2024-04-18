package no.uib.inf101.Arkanoid.model;


import no.uib.inf101.Arkanoid.configuration.GameConfig;
import no.uib.inf101.Arkanoid.controller.ControllableArkanoidModel;
import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Timer;


public class ArkanoidModel implements ViewableArkanoidModel, ControllableArkanoidModel {

    private ArkanoidBoard board;
    private Player player;
    private Ball ball;
    private List<Brick> bricks;
    private GameState gameState;
    private int gameRate;
    private Timer timer;

    public ArkanoidModel(ArkanoidBoard board, Player player, Ball ball) {
        this.board = board;
        this.player = player;
        this.ball = ball;
        this.bricks = new ArrayList<>();
        this.gameState = GameState.ACTIVE_GAME;
        this.gameRate = 16;
        levelOneBricks();
        this.player.startPos(board);

        timer = new Timer(gameRate, e -> clockTick());
        setTimer();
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
    public Iterable<GridCell<CellContent>> getTilesOnPlayer() {
        return player;
    }

    @Override
    public void movePlayer(int move) {
        Player testPlayer = this.player.shiftedBy(move);
        if (legalMove(testPlayer)) {
            //board.setValueOnCells(player.getPos(), player.getSize(), CellContent.EMPTY);
            this.player = testPlayer;
            //board.setValueOnCells(player.getPos(), player.getSize(), player.getContent());
        }
    }

    public void moveBallOnBoard() {
        int boardWidth = board.getWidth();
        int boardHeight = board.getHeight();
        ballMeetsWall(boardWidth, boardHeight);
        ball.moveBall();

        for (GridCell<CellContent> cell : board) {
            if (checkCollision(this.ball, cell));
        }
    }

    private void ballMeetsWall(int boardWidth, int boardHeight) {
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

    public boolean checkCollision(Ball ball, GridCell<CellContent> cell) {
        // Calculate the center of the ball
        double centerX = ball.getX() + ball.getSize() / 2;
        double centerY = ball.getY() + ball.getSize() / 2;
    
        // Calculate the bricks bounding box
        Point cellPos = getPixelPosition(cell.pos());
        int cellLeft = cellPos.x;
        int cellRight = cellPos.x + GameConfig.PREFFEREDSIZE;
        int cellTop = cellPos.y;
        int cellBottom = cellPos.y + GameConfig.PREFFEREDSIZE;
        
        // Calculate the balls bounding box
        double ballLeft = centerX - ball.getSize() / 2;
        double ballRight = centerX + ball.getSize() / 2;
        double ballTop = centerY - ball.getSize() / 2;
        double ballBottom = centerY + ball.getSize() / 2;
    
        // Sjekk om det er en overlapping
        if (ballRight < cellLeft || ballLeft > cellRight || ballBottom < cellTop || ballTop > cellBottom) {
            return false; 
        }
        return true; 
    }

    private Point getPixelPosition(CellPosition pos) {
        int row = pos.row();
        int col = pos.col();
        int x = GameConfig.OUTERMARGIN + col * (GameConfig.PREFFEREDSIZE + GameConfig.CELLMARGIN);
        int y = GameConfig.OUTERMARGIN + row * (GameConfig.PREFFEREDSIZE + GameConfig.CELLMARGIN);
        return new Point(x,y);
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

    public void levelOneBricks() {
        int limitLeftCol = 4;
        int limitRightCol = 25;

        for (int row = 2; row < board.rows() / 2; row++) {
            for (int col = limitLeftCol; col <= limitRightCol; col++) {
                CellPosition pos = new CellPosition(row, col);
                Brick brick = new Brick(pos);
                bricks.add(brick);
                board.set(pos, brick.getContent());
            }
        }
    }

    public List<Brick> getBricks() {
        return this.bricks;
    }

    @Override
    public Iterable<GridCell<CellContent>> getBricksOnBoard() {
        List<GridCell<CellContent>> list = new ArrayList<>();
        for (Brick brick : bricks) {
            for (GridCell<CellContent> cell : brick) {
                list.add(cell);
            }
        }
        return list;
    }
}


