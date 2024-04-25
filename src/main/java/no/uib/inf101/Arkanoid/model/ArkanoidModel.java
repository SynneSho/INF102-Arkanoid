package no.uib.inf101.Arkanoid.model;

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
    private Level level;

    public ArkanoidModel(ArkanoidBoard board, Player player, Ball ball) {
        this.board = board;
        this.player = player;
        this.ball = ball;
        this.bricks = new ArrayList<>();
        this.gameState = GameState.START;
        this.level = Level.LevelOne;
        this.gameRate = 16; // vurdere å ikke ha denne som feltvariabel, men hente i en metode?
        this.score = 0;
        this.highScore = 0;

        this.player.startPos(board);
        this.ball.setStartPos();
        this.setLevel();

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

    @Override
    public int getHighScore() {
        return this.highScore;
    }

    @Override
    public int getScore() {
        return this.score;
    }

    /**
     * Moves the ball on the board, checks for collisions with the walls, 
     * the player and bricks. It handles the interactions when a collision 
     * is detected. This method coordinates the ball's movement on the 
     * board and updates the game state accordingly.
    */
    public void moveBallOnBoard() {
        Point dimensions = board.getPixelPosition(
                new CellPosition(board.rows(), board.cols()));
        int boardWidth = dimensions.x;
        int boardHeight = dimensions.y;

        ball.moveBall();
        checkCollisionWithWall(boardWidth, boardHeight);
        checkCollisionwithPlayer();

        for (Brick brick : bricks) {
            if (checkCollision(this.ball, brick)) {
                updateBrickList();
                handleCollision(brick);
                break;
            }
        }
    }

    private void checkCollisionWithWall(int boardWidth, int boardHeight) {
        int margin = board.getOuterMargin();
        int upperMargin = board.getUpperMargin();

        if (ball.getX() <= margin) {
            ball.setX(margin);
            ball.changeXvelocity();
        } else if (ball.getX() + ball.getSize() > boardWidth) {
            ball.setX(boardWidth - ball.getSize());
            ball.changeXvelocity();
        }

        if (ball.getY() <= upperMargin) {
            ball.setY(upperMargin);
            ball.changeYvelocity();
        } else if (ball.getY() + ball.getSize() >= boardHeight) {
            this.gameState = GameState.GAME_OVER;
        }
    }

    private void checkCollisionwithPlayer() {
        Point playerPos = board.getPixelPosition(this.player.getPos());
        int playerLeft = playerPos.x;
        int playerRight = playerPos.x + (board.getCellHeight() * player.getSize());
        int playerTop = playerPos.y;

        double ballLeft = ball.getX();
        double ballRight = ballLeft + (ball.getSize() - 1);
        double ballTop = ball.getY();
        double ballBottom = ballTop + (ball.getSize() - 1);

        if (ballBottom >= playerTop &&
                ballTop < playerTop &&
                ballLeft <= playerRight &&
                ballRight >= playerLeft) {
            ball.setY(playerTop - ball.getSize());
            ball.changeYvelocity();
        }
    }

    private boolean checkCollision(Ball ball, Brick brick) {
        // Calculate the bricks bounding box
        Point brickPos = board.getPixelPosition(brick.getPos());
        int brickLeft = brickPos.x;
        int brickRight = brickPos.x + (board.getCellHeight() * brick.getSize());
        int brickTop = brickPos.y;
        int brickBottom = brickPos.y + board.getCellHeight();

        // Calculate the balls bounding box
        double ballLeft = ball.getX();
        double ballRight = ballLeft + ball.getSize();
        double ballTop = ball.getY();
        double ballBottom = ballTop + ball.getSize();

        if (collisionFromBottom(ballTop, ballBottom, ballRight,
                ballLeft, brickBottom, brickRight,
                brickLeft, brick) ||
                collisionFromTop(ballTop, ballBottom, ballRight,
                        ballLeft, brickTop, brickRight,
                        brickLeft, brick)
                ||
                collisionFromRight(ballTop, ballBottom, ballRight,
                        ballLeft, brickTop, brickRight,
                        brickBottom, brick)
                ||
                collisionFromLeft(ballTop, ballBottom, ballRight,
                        ballLeft, brickTop, brickBottom,
                        brickLeft, brick)) {
            return true;
        }

        return false;
    }

    private boolean collisionFromRight(double ballTop, double ballBottom,
            double ballRight, double ballLeft,
            int brickTop, int brickRight, int brickBottom, Brick brick) {

        if (ballLeft < brickRight &&
                ballRight > brickRight &&
                ballBottom > brickTop &&
                ballTop < brickBottom) {
            ball.setX(brickRight);
            ball.changeXvelocity();

            return true;
        }
        return false;
    }

    private boolean collisionFromLeft(double ballTop, double ballBottom,
            double ballRight, double ballLeft,
            int brickTop, int brickBottom, int brickLeft,
            Brick brick) {

        if (ballRight > brickLeft &&
                ballLeft < brickLeft &&
                ballBottom > brickTop &&
                ballTop < brickBottom) {
            ball.setX(brickLeft - (ball.getSize()));
            ball.changeXvelocity();
            return true;
        }
        return false;
    }

    private boolean collisionFromBottom(double ballTop, double ballBottom,
            double ballRight, double ballLeft,
            int brickBottom, int brickRight,
            int brickLeft, Brick brick) {

        if (ballTop < brickBottom &&
                ballBottom > brickBottom &&
                ballRight > brickLeft &&
                ballLeft < brickRight) {
            ball.setY(brickBottom + ball.getSize());
            ball.changeYvelocity();
            return true;
        }
        return false;
    }

    private boolean collisionFromTop(double ballTop, double ballBottom,
            double ballRight, double ballLeft, int brickTop,
            int brickRight, int brickLeft, Brick brick) {

        if (ballBottom > brickTop &&
                ballTop < brickTop &&
                ballRight > brickLeft &&
                ballLeft < brickRight) {
            ball.setY(brickTop - (ball.getSize()));
            ball.changeYvelocity();
            return true;
        }
        return false;
    }

    /**
     * Updates the {@link CellContent} on the brick that is hit
     * Checks if the board is empty, and updates the score.
     * 
     * @param brick
     */
    private void handleCollision(Brick brick) {
        if (brick.getContent() == CellContent.BASIC_BRICK) {
            brick.setContent(CellContent.EMPTY);
        }
        if (brick.getContent() == CellContent.STRONG_BRICK) {
            brick.setContent(CellContent.BASIC_BRICK);
        }
        if (brick.getContent() == CellContent.STRONGER_BRICK) {
            brick.setContent(CellContent.STRONG_BRICK);
        }
        if (emptyBoard()) {
            ball.setStartPos();
            setLevel();
        }
        updateScore(brick);
    }

    // allEmpty setningen er kopiert fra chatGPT
    private boolean emptyBoard() {
        boolean allEmpty = bricks.stream().allMatch(brick -> brick.getContent() == CellContent.EMPTY);
        if (allEmpty) {
            this.level = Level.LevelTwo;
            return true;
        }
        return false;
    }

    private void updateScore(Brick brick) {
        score += 10;
        if (score > highScore) {
            highScore = score;
        }
    }


    /**
     * Checks if a player's move is within the grid.
     * 
     * @param player The current player
     * @return       True if the move is legal, false otherwise
     */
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
        if (this.gameState == GameState.ACTIVE_GAME) {
            moveBallOnBoard();
        }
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
    public void setTimer() {
        if (this.gameState == GameState.ACTIVE_GAME) {
            timer.start();
        } else {
            timer.stop();
        }
    }
    
    /**
     * Updates the board placing the bricks for level one
     */
    private void levelOneBricks() {
        int limitLeftCol = 4;
        int limitRightCol = 25;
        int limitUpperRow = 2;
        int limitLowerRow = board.rows() / 2;
        
        for (int row = limitUpperRow; row < limitLowerRow; row++) {
            for (int col = limitLeftCol; col < limitRightCol; col += 2) {
                CellPosition pos = new CellPosition(row, col);
                Brick brick = new Brick(pos);
                if (row <= limitUpperRow + 1) {
                    brick.setContent(CellContent.STRONG_BRICK);
                }
                bricks.add(brick);
            }
        }
    }
    
    /**
     * Updates the board, placing the bricks for level two
     */
    private void levelTwoBricks() {
        int limitLeftCol = 4;
        int limitRightCol = 25;
        int limitUpperRow = 2;
        int limitLowerRow = board.rows() / 2;
        
        for (int row = limitUpperRow; row < limitLowerRow; row++) {
            for (int col = limitLeftCol; col < limitRightCol; col += 2) {
                CellPosition pos = new CellPosition(row, col);
                Brick brick = new Brick(pos);
                if (row % 2 == 0) {
                    brick.setContent(CellContent.STRONG_BRICK);
                }
                bricks.add(brick);
            }
            
        }
    }
    
    /**
     * Updates the level in the game
     */
    private void setLevel() {
        if (this.level == Level.LevelOne) {
            levelOneBricks();
        }
        if (this.level == Level.LevelTwo) {
            levelTwoBricks();
        }
    }

    @Override
    public void resetGame() {
        clearBrickList();
        this.level = Level.LevelOne;
        setLevel();
        player.startPos(board);
        ball.setStartPos();
        gameState = GameState.ACTIVE_GAME;
        score = 0;
    }
}
