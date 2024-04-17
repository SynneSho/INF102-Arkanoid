package no.uib.inf101.Arkanoid.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;


public class TestPlayer {

    /**
     * Testing that the player is placed at the center of 
     * the board
     */
    @Test
    public void testInitializePlacedPlayer() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player();
        player.startPos(board);

        List<GridCell<CellContent>> list = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            list.add(cell);
        } 

        assertEquals(3, list.size());
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 6), CellContent.PLAYER_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(list.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));
    }

        /** 
    * Testing that the player moves in the correct direction
    */
    @Test
    public void testMovePlayerRight() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player().shiftedBy(1);

        List<GridCell<CellContent>> rightList = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            rightList.add(cell);
            if (cell.value() == CellContent.PLAYER_BRICK) {
                System.out.println(cell.pos());
            }
        } 
    
        assertEquals(3, rightList.size());
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(0, 1), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(0, 2), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(0, 3), CellContent.PLAYER_BRICK)));
    }


    @Test
    public void testMovePlayerLeft() {
        ArkanoidBoard board = new ArkanoidBoard(8, 10);
        Player player = new Player();
        player.startPos(board);
        player = player.shiftedBy(-1);

        List<GridCell<CellContent>> rightList = new ArrayList<>();
        for (GridCell<CellContent> cell : player) {
            rightList.add(cell);
        } 
    
        assertEquals(3, rightList.size());
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 5), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 4), CellContent.PLAYER_BRICK)));
        assertTrue(rightList.contains(new GridCell<>(new CellPosition(6, 3), CellContent.PLAYER_BRICK)));
    }
}
