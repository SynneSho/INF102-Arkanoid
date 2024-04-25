package no.uib.inf101.Arkanoid.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;

public class TestBrick {

    @Test
    public void testHashCodeAndEquals() {
        Brick b1 = new Brick(new CellPosition(1, 2));
        Brick b2 = new Brick(new CellPosition(1, 2));
        Brick b3 = new Brick(new CellPosition(2, 3));
    
        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
        assertNotEquals(b1, b3);
      }
    
}
