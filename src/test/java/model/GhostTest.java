// JUnit
package model;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GhostTest {

    @Test
    void testConstructorAndInitialState() {
        Position pos = new Position(5, 5);
        Ghost ghost = new Ghost(pos);

        assertEquals(pos, ghost.getPosition());
        assertTrue(ghost.isAlive());
        assertEquals('G', ghost.getSymbol());
    }

    @Test
    void testMove() {
        Ghost ghost = new Ghost(new Position(2, 2));
        ghost.move(1, 0);

        assertEquals(3, ghost.getPosition().getX());
        assertEquals(2, ghost.getPosition().getY());
    }

    @Test
    void testSetPoweredColorNormal() {
        Ghost ghost = new Ghost(new Position(0,0));
        ghost.setPoweredColor(false, 0);

        assertEquals(new TextColor.RGB(255,0,0), ghost.getColor());
    }

    @Test
    void testSetPoweredColorPoweredEarly() {
        Ghost ghost = new Ghost(new Position(0,0));
        ghost.setPoweredColor(true, 20); // > 12 ticks
        assertEquals(new TextColor.RGB(255,255,255), ghost.getColor());
    }

    @Test
    void testSetPoweredColorPoweredBlinkEvenOdd() {
        Ghost ghost = new Ghost(new Position(0,0));
        ghost.setPoweredColor(true, 12); // even
        assertEquals(new TextColor.RGB(255,255,255), ghost.getColor());

        ghost.setPoweredColor(true, 11); // odd
        assertEquals(new TextColor.RGB(255,0,0), ghost.getColor());
    }

    @Test
    void testDieAndRespawn() {
        Position start = new Position(5,5);
        Ghost ghost = new Ghost(start);

        ghost.die();
        assertFalse(ghost.isAlive());
        assertEquals(new Position(-1,-1), ghost.getPosition());

        // Simula respawn
        for(int i = 0; i < 24; i++) ghost.update();
        assertTrue(ghost.isAlive());
        assertEquals(start, ghost.getPosition());
    }

    @Test
    void testReset() {
        Position start = new Position(3,3);
        Ghost ghost = new Ghost(start);
        ghost.die();
        ghost.reset();

        assertTrue(ghost.isAlive());
        assertEquals(start, ghost.getPosition());
    }

    @Test
    void testLastDirection() {
        Ghost ghost = new Ghost(new Position(0,0));
        int[] dir = new int[]{1,0};
        ghost.setLastDirection(dir);

        assertArrayEquals(dir, ghost.getLastDirection());
    }
}
