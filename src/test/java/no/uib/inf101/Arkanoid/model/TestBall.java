package no.uib.inf101.Arkanoid.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestBall {

    @Test
    public void testInitialPos() {
        Ball ball = new Ball();
        
        double expected_x = 0;
        double expected_y = 0;
        
        assertEquals(expected_x, ball.getX());
        assertEquals(expected_y, ball.getY());
    }
    
    @Test
    public void testMoveBall() {
        Ball ball = new Ball();
        ball.moveBall();
        
        double expected_x = -5.5;
        double expected_y = -5.5;
        
        assertEquals(expected_x, ball.getX());
        assertEquals(expected_y, ball.getY());
        
        //Changing the direction (velocity)
        ball.changeXvelocity();
        ball.changeYvelocity();
        //Moving the ball two times after changing the direction
        ball.moveBall();
        ball.moveBall();

        double new_x = 5.5;
        double new_y = 5.5;

        assertEquals(new_x, ball.getX());
        assertEquals(new_y, ball.getY());
    }


    
}
