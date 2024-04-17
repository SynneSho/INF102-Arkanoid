package no.uib.inf101.Arkanoid.model;


import no.uib.inf101.Arkanoid.controller.ControllableArkanoidModel;
import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public class ArkanoidModel implements ViewableArkanoidModel, ControllableArkanoidModel {

    private ArkanoidBoard board;
    private Player player;
    private Ball ball;
    private GameState gameState;
    private int gameRate;

    public ArkanoidModel(ArkanoidBoard board, Player player, Ball ball) {
        this.board = board;
        this.player = player;
        this.ball = ball;
        this.gameState = GameState.PAUSE;
        this.gameRate = 0;
        board.levelOneBricks();
        this.player.startPos(board);
        board.setValueOnCells(player.getPos(), player.getSize(), player.getContent());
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
        if (gameState == GameState.ACTIVE_GAME) {
            this.ball.moveBall();
        }
    }



        //     while (true) {
        //         this.ball.moveBall();
        //         try {
        //             Thread.sleep(gameRate);
        //         } catch (InterruptedException e) {
        //             Thread.currentThread().interrupt();
        //         }
        //     }
        // }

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
    public int moveRate() {
        return gameRate;
    }
}

    
    // @Override
    // public int moveRate() {
    //     return 1000;
    // }



    // @Override
    // public void clockTick() {
    //     this.ball.moveBall();
    //     if(ball.collides()){
    //         this.ball.reverseVelocity();
    //         this.brick.removeAffectedBrick();
    //         updateScore();
    //     }

    //     this.clockTick();
    //     this.repaint();

    // }

