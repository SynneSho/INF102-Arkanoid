package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

public class ArkanoidBoard extends Grid<Color> {


    private List<Color> listOfColors;
    private static Color defaultColor = Color.BLACK;


    public ArkanoidBoard(int rows, int cols) {
        super(rows, cols, defaultColor);
        this.listOfColors = new ArrayList<>(Arrays.asList(
            Color.RED, Color.BLUE, Color.YELLOW, Color.PINK, 
            Color.GREEN, Color.CYAN, Color.DARK_GRAY, Color.WHITE));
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
        System.out.println(this.get(new CellPosition(4, 13)));
        System.out.println(this.get(new CellPosition(11, 5)));
    }

}
