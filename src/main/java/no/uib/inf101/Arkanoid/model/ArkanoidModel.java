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
    private int score;
    private int highScore;

    public ArkanoidModel(ArkanoidBoard board, Player player, Ball ball) {
        this.board = board;
        this.player = player;
        this.ball = ball;
        this.bricks = new ArrayList<>();
        this.gameState = GameState.ACTIVE_GAME;
        this.gameRate = 16;
        this.score = 0;
        this.highScore = 0;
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
    public Iterable<GridCell<CellContent>> getBricksOnBoard() {
        List<GridCell<CellContent>> list = new ArrayList<>();
        for (Brick brick : bricks) {
            for (GridCell<CellContent> cell : brick) {
                list.add(cell);
            }
        }
        return list;
    }

    @Override
    public void movePlayer(int move) {
        Player testPlayer = this.player.shiftedBy(move);
        if (legalMove(testPlayer)) {
            this.player = testPlayer;
        }
    }

    public void moveBallOnBoard() {
        int boardWidth = board.getWidth();
        int boardHeight = board.getHeight();
        ballMeetsWall(boardWidth, boardHeight);
        ballMeetsPlayer();
        ball.moveBall();


        for (Brick brick : bricks) {
            if (checkCollision(this.ball, brick)) {
                updateBrickList();
                break;
            }
        }
    }

    private void ballMeetsPlayer() {
        Point playerPos = getPixelPosition(this.player.getPos());
        int playerLeft = playerPos.x;
        int playerRight = playerPos.x + (board.getCellSize() * player.getSize());
        int playerTop = playerPos.y;

        double ballLeft = ball.getX();
        double ballRight = ballLeft + ball.getSize();
        double ballTop = ball.getY();
        double ballBottom = ballTop + ball.getSize();

        if (ballBottom >= playerTop &&
            ballTop < playerTop &&
            ballLeft <= playerRight &&
            ballRight >= playerLeft) {
                ball.setY(playerTop - ball.getSize());
                ball.changeYvelocity();
            }
    }

    private void ballMeetsWall(int boardWidth, int boardHeight) {
        int margin = GameConfig.OUTERMARGIN;

        if (ball.getX() <= margin) {
            ball.setX(margin);  
            ball.changeXvelocity();
        } else if (ball.getX() + ball.getSize() > boardWidth) {
            ball.setX(boardWidth - ball.getSize());  
            ball.changeXvelocity();
        }
    
        if (ball.getY() <= margin) {
            ball.setY(margin);  
            ball.changeYvelocity();
        } else if (ball.getY() + ball.getSize() >= boardHeight) {
            this.gameState = GameState.GAME_OVER;
        }
    }


    private boolean checkCollision(Ball ball, Brick brick) {
        // Calculate the bricks bounding box
        Point brickPos = getPixelPosition(brick.getPos());
        int brickLeft = brickPos.x;
        int brickRight = brickPos.x + (GameConfig.PREFFEREDSIZE * brick.getSize());
        int brickTop = brickPos.y;
        int brickBottom = brickPos.y + GameConfig.PREFFEREDSIZE;
        
        // Calculate the balls bounding box
        double ballLeft = ball.getX();
        double ballRight = ballLeft + ball.getSize();
        double ballTop = ball.getY();
        double ballBottom = ballTop + ball.getSize();

        boolean collided = false;

        // Check collision from left
        if (!collided &&
            ballRight >= brickLeft && 
            ballLeft < brickLeft && 
            ballBottom > brickTop && 
            ballTop < brickBottom) {
                ball.setX(brickLeft - ball.getSize());
                ball.changeXvelocity();
                score += brick.getContent().getPoints();
                brick.changeContent(CellContent.EMPTY);
                collided = true;
        }
    
        // Check collision from right
        if (!collided &&
            ballLeft <= brickRight && 
            ballRight > brickRight && 
            ballBottom > brickTop && 
            ballTop < brickBottom) {
                ball.setX(brickRight);
                ball.changeXvelocity();
                score += brick.getContent().getPoints();
                brick.changeContent(CellContent.EMPTY);
                collided = true;
        }
    
        // Check collision from top
        if (!collided && 
            ballBottom >= brickTop && 
            ballTop < brickTop && 
            ballRight > brickLeft && 
            ballLeft < brickRight) {
                ball.setY(brickTop - (ball.getSize() + 1));
                ball.changeYvelocity();
                score += brick.getContent().getPoints();
                brick.changeContent(CellContent.EMPTY);
                collided = true;
        }
    
        // Check collision from bottom
        if (!collided &&
            ballTop <= brickBottom && 
            ballBottom > brickBottom && 
            ballRight > brickLeft && 
            ballLeft < brickRight) {
                ball.setY(brickBottom + ball.getSize());
                ball.changeYvelocity();
                score += brick.getContent().getPoints();
                brick.changeContent(CellContent.EMPTY);
                collided = true;
        }
        return collided;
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

    private void updateBrickList() {
        List<Brick> updatedList = new ArrayList<>();
        for (Brick brick : bricks) {
            if (!(brick.getContent() == CellContent.EMPTY)) {
                updatedList.add(brick);
            }
        }
        bricks = updatedList;
    }

    private void clearBrickList() {
        bricks = new ArrayList<>();
    }
    


    @Override
    public void clockTick() {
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
        else if (this.gameState == GameState.PAUSE) {
            timer.stop();
        }
        else if (this.gameState == GameState.GAME_OVER){
            timer.stop();
        }
    }

    public void levelOneBricks() {
        int limitLeftCol = 4;
        int limitRightCol = 25;

        for (int row = 2; row < board.rows() / 2; row++) {
            for (int col = limitLeftCol; col < limitRightCol; col += 2) {
                CellPosition pos = new CellPosition(row, col);
                Brick brick = new Brick(pos);
                bricks.add(brick);
            }
        }
    }

    @Override
    public void resetGame() {
        clearBrickList();
        levelOneBricks();
        player.startPos(board);
        ball = new Ball();
        gameState = GameState.ACTIVE_GAME;
        updateScore();
    }

    private void updateScore(){
        if (score > highScore) {
            highScore = score;
        }
        score = 0;
    }
}


