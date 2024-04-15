package no.uib.inf101.Arkanoid.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;

public class TestArkanoidModel {

    /** 
    * Testing that the player moves in the correct direction
    */
    @Test
    public void testMovePlayerRight() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player(board);
        ArkanoidModel model = new ArkanoidModel(board, player);
        model.movePlayer(1);

        List<GridCell<CellContent>> list = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            list.add(cell);
        } 
    
        assertEquals(3, list.size());
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 7), CellContent.PLAYER_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 6), CellContent.PLAYER_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
    }

    @Test
    public void testMovePlayerLeft() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player(board);
        ArkanoidModel model = new ArkanoidModel(board, player);
        model.movePlayer(-1);

        List<GridCell<CellContent>> list = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            list.add(cell);
        } 
    
        assertEquals(3, list.size());
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 3), CellContent.PLAYER_BRICK)));
    }



    
}
