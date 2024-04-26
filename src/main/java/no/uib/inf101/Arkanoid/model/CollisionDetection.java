package no.uib.inf101.Arkanoid.model;

import java.awt.Point;

import no.uib.inf101.grid.CellPosition;

public class CollisionDetection {

    private Ball ball;
    private ArkanoidBoard board;
    private int boardWidth;
    private int boardHeight;
    private Player player;

    
    public CollisionDetection(Ball ball, ArkanoidBoard board, Player player) {
        this.ball = ball;
        this.board = board;
        this.player = player;
        
        Point dim = board.getPixelPosition(
                new CellPosition(board.rows(), board.cols()));

        this.boardWidth = dim.x;
        this.boardHeight = dim.y;
    }

    /**
     * Checks if the ball collides with the left, right or
     * top of the game board, and changes the velocity accordingly
     */
    public void collisionWithWall() {
        double margin = board.getOuterMargin();
        double upperMargin = board.getUpperMargin();

    
        if (ball.getX() <= margin) {
            ball.setX(margin);
            ball.changeXvelocity();
        } else if (ball.getX() + ball.getSize() >= boardWidth) {
            ball.setX(boardWidth - ball.getSize());
            ball.changeXvelocity();
        }
    
        if (ball.getY() <= upperMargin) {
            ball.setY(upperMargin);
            ball.changeYvelocity();
        }   
    }

    /**
     * Check if the ball moves in an illegal position within the
     * game board
     * 
     * @return true if legal move, false otherwive
     */
    public boolean legalBallMove() {
        if (ball.getY() + ball.getSize() >= boardHeight) {
            return false;
        }
        return true;
    }


    /**
     * Checks if the ball collide with the player, and
     * changes the velocity and ball position accordingly
     * 
     */
    public void collisionwithPlayer() {
        Point playerPos = board.getPixelPosition(this.player.getPos());
        int playerLeft = playerPos.x;
        double playerRight = playerPos.x + (board.getCellSize() * this.player.getSize());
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

    /**
     * Checks if the ball collides with a specified brick on the board.
     * This method calculates the bounding boxes of both the ball and the brick
     * and checks if there is any overlap between them from any direction.
     *
     * @param ball The ball whose collision is being checked.
     * @param brick The brick with which collision is being checked.
     * @return true if there is a collision between the ball and the brick, false otherwise.
     */
    public boolean checkCollision(Ball ball, Brick brick) {
        // Calculate the bricks bounding box
        Point brickPos = board.getPixelPosition(brick.getPos());
        int brickLeft = brickPos.x;
        double brickRight = brickPos.x + (board.getCellSize()*brick.getSize());
        int brickTop = brickPos.y;
        double brickBottom = brickPos.y + board.getCellSize();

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
                brickLeft, brick) ||
            collisionFromRight(ballTop, ballBottom, ballRight,
                ballLeft, brickTop, brickRight,
                brickBottom, brick) ||
            collisionFromLeft(ballTop, ballBottom, ballRight,
                ballLeft, brickTop, brickBottom,
                brickLeft, brick)) {
            return true;
        }

        return false;
    }

    private boolean collisionFromRight(double ballTop, double ballBottom,
            double ballRight, double ballLeft, double brickTop, 
            double brickRight, double brickBottom, Brick brick) {

        if (ballLeft < brickRight &&
            ballRight > brickRight &&
            ballBottom > brickTop &&
            ballTop < brickBottom) {
            ball.changeXvelocity();
            ball.setX(brickRight+1);
            return true;
        }
        return false;
    }

    private boolean collisionFromLeft(double ballTop, double ballBottom,
            double ballRight, double ballLeft,
            double brickTop, double brickBottom, double brickLeft,
            Brick brick) {

        if (ballRight > brickLeft &&
                ballLeft < brickLeft &&
                ballBottom > brickTop &&
                ballTop < brickBottom) {
                ball.changeXvelocity();
            ball.setX(brickLeft - (ball.getSize()+1));
            return true;
        }
        return false;
    }

    private boolean collisionFromBottom(double ballTop, double ballBottom,
            double ballRight, double ballLeft,
            double brickBottom, double brickRight,
            double brickLeft, Brick brick) {

        if (ballTop < brickBottom &&
            ballBottom > brickBottom &&
            ballRight > brickLeft &&
            ballLeft < brickRight) {
            ball.changeYvelocity();
            ball.setY(brickBottom+1);
            return true;
        }
        return false;
    }

    private boolean collisionFromTop(double ballTop, double ballBottom,
            double ballRight, double ballLeft, double brickTop,
            double brickRight, double brickLeft, Brick brick) {

        if (ballBottom > brickTop &&
                ballTop < brickTop &&
                ballRight > brickLeft &&
                ballLeft < brickRight) {
                ball.changeYvelocity();
            ball.setY(brickTop - (ball.getSize()+1));
            return true;
        }
        return false;
    }

}
