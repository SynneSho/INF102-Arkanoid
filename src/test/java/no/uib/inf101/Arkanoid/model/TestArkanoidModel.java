package no.uib.inf101.Arkanoid.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;

public class TestArkanoidModel {

    /**
     * Testing that the bricks is placed correctly in the
     * on the board when constructing a new model
     */
    @Test
    public void testBrickCornerPlacement() {
        ArkanoidBoard board = new ArkanoidBoard(20, 30);
        Player player = new Player();
        Ball ball = new Ball();
        ArkanoidModel model = new ArkanoidModel(board, player, ball);

        List<GridCell<CellContent>> list = new ArrayList<>();
        for (GridCell<CellContent> cell : model.getBricksOnBoard()) {
            list.add(cell);
        }

        assertEquals(176, list.size());
        assertTrue(list.contains(new GridCell<>(new CellPosition(2, 4), CellContent.STRONG_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(2, 25), CellContent.STRONG_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(9, 4), CellContent.BASIC_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(9, 25), CellContent.BASIC_BRICK)));
        assertFalse(list.contains(new GridCell<>(new CellPosition(2, 3), CellContent.STRONG_BRICK)));
        assertFalse(list.contains(new GridCell<>(new CellPosition(2, 26), CellContent.STRONG_BRICK)));
        assertFalse(list.contains(new GridCell<>(new CellPosition(10, 4), CellContent.BASIC_BRICK)));
        assertFalse(list.contains(new GridCell<>(new CellPosition(10, 25), CellContent.BASIC_BRICK)));

    }

    /**
     * Testing that the player moves in the correct direction
     */
    @Test
    public void testMovePlayerRight() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player();
        Ball ball = new Ball();
        ArkanoidModel model = new ArkanoidModel(board, player, ball);
        model.movePlayer(1);

        List<GridCell<CellContent>> rightList = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            rightList.add(cell);
        }

        assertEquals(3, rightList.size());
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 6), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));
    }

    @Test
    public void testMovePlayerLeft() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player();
        Ball ball = new Ball();
        ArkanoidModel model = new ArkanoidModel(board, player, ball);
        model.movePlayer(-1);

        List<GridCell<CellContent>> leftList = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            leftList.add(cell);
        }

        assertEquals(3, leftList.size());
        assertTrue(leftList.contains(new GridCell<>(new CellPosition(6, 6), CellContent.PLAYER_BRICK)));
        assertTrue(leftList.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(leftList.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));
    }

    @Test
    public void testLegalMove() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player();
        Ball ball = new Ball();
        ArkanoidModel model = new ArkanoidModel(board, player, ball);
        model.movePlayer(4);

        List<GridCell<CellContent>> rightList = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            rightList.add(cell);
        }

        /**
         * Verifies that the player remains in the original
         * position after attempting an illegal move (right side)
         */
        assertEquals(3, rightList.size());
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 6), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));

        model.movePlayer(4);
        List<GridCell<CellContent>> leftList = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            leftList.add(cell);
        }

        /**
         * Verifies that the player remains in the original
         * position after attempting an illegal move (left side)
         */
        assertEquals(3, leftList.size());
        assertTrue(leftList.contains(new GridCell<>(new CellPosition(6, 6), CellContent.PLAYER_BRICK)));
        assertTrue(leftList.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(leftList.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));
    }

}
