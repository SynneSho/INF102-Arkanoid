package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

public class ArkanoidBoard extends Grid<Color> {


    private List<Color> listOfColors;


    public ArkanoidBoard(int rows, int cols) {
        super(rows, cols);
        this.listOfColors = new ArrayList<>(Arrays.asList(
            Color.RED, Color.BLUE, Color.YELLOW, Color.PINK, Color.GREEN, Color.CYAN, Color.DARK_GRAY, Color.WHITE));
    }   


    /**
     * 
     * Updates the board, placing the bricks
     * for level 1 
     * 
     * @return a 
     */
    public void levelOneBoard() {
        List<Brick> listOfBricks = new ArrayList<>();

        for (int row = 1; row < 5; row++) {
            for (int col = 2; col < this.cols() - 2; col ++) {
                CellPosition cellPos = new CellPosition(row, col);
                Brick brick = new Brick(cellPos, listOfColors.get(col-2));
                listOfBricks.add(brick);
            }
        }
        placeBricks(listOfBricks);

    }


    /**
     * Method that places the brick on the
     * start board
     * 
     * @param bricks
     */
    private void placeBricks(List<Brick> bricks) {
        for (Brick brick : bricks) {
            CellPosition pos = brick.getPos();
            Color color = brick.getColor();

            this.set(pos, color);

            
        }

    }
}
