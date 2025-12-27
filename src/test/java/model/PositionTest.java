package model;

import model.entities.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void constructorAndGettersWork() {
        Position p = new Position(2, 3);
        assertEquals(2, p.getX());
        assertEquals(3, p.getY());
    }

    @Test
    void moveChangesCoordinatesCorrectly() {
        Position p = new Position(5, 5);
        Position moved = p.move(1, -2);

        assertEquals(6, moved.getX());
        assertEquals(3, moved.getY());
    }

    @Test
    void equalsSameCoordinates() {
        assertEquals(new Position(1, 1), new Position(1, 1));
    }

    @Test
    void equalsDifferentCoordinates() {
        assertNotEquals(new Position(1, 1), new Position(2, 1));
    }
}
