package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    void playerStartsAtCorrectPosition() {
        Player player = new Player(new Position(10, 10));
        assertEquals(10, player.getPosition().getX());
        assertEquals(10, player.getPosition().getY());
    }
}
