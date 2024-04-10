package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

public class ArkanoidBoard extends Grid<Color> {


    private static final Color defaultColor = Color.BLACK;
    private static final List<Color> listOfColors = new ArrayList<>
        (Arrays.asList(
            Color.decode("#CB4154"), //Red
            Color.decode("#50C878"), //Green
            Color.decode("#FED85D"), //Yellow
            Color.PINK, 
            Color.decode("#56A0D3"), //Blue 
            Color.decode("#8806CE"), //Purple 
            Color.decode("#77B5FE"), //DarkBlue 
            Color.decode("#FF9933"))); //Orange
    

    public ArkanoidBoard(int rows, int cols) {
        super(rows, cols, defaultColor);
    }

    /**
     * 
     * Updates the board, placing the bricks
     * for level 1.
     * 
     */
    public void levelOneBoard() {
        List<Brick> listOfBricks = new ArrayList<>();
        int colorIndex = 0;

        for (int row = 2; row < 10; row++) {
            for (int col = 4; col < this.cols() - 5; col += 2) {
                CellPosition cellPos = new CellPosition(row, col);
                Brick brick = new Brick(cellPos, listOfColors.get(colorIndex));
                listOfBricks.add(brick);

                colorIndex++;
                if (colorIndex == listOfColors.size()) {
                    colorIndex = 0;
                }
            }
        }
        placeBricks(listOfBricks);

    }


    /**
     * Method that places the brick on the
     * start board
     * 
     * @param bricks List of bricks to place on
     *               the board
     */
    private void placeBricks(List<Brick> bricks) {
        for (Brick brick : bricks) {
            CellPosition pos = brick.getPos();
            CellPosition secondPos = new CellPosition(pos.row(), pos.col() + 1);
            Color color = brick.getColor();
            

            this.set(pos, color);
            this.set(secondPos, color);
        }
    }

}
