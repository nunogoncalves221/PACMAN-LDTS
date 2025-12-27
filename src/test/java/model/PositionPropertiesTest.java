package model;

import model.entities.Position;
import net.jqwik.api.*;
import static org.junit.jupiter.api.Assertions.*;

class PositionPropertiesTest {

    @Property
    void moveIsReversible(
            @ForAll int x,
            @ForAll int y,
            @ForAll int dx,
            @ForAll int dy
    ) {
        Position p = new Position(x, y);
        Position result = p.move(dx, dy).move(-dx, -dy);
        assertEquals(p, result);
    }

    @Property
    void moveAddsDeltaCorrectly(
            @ForAll int x,
            @ForAll int y,
            @ForAll int dx,
            @ForAll int dy
    ) {
        Position p = new Position(x, y);
        Position moved = p.move(dx, dy);

        assertEquals(x + dx, moved.getX());
        assertEquals(y + dy, moved.getY());
    }
}
