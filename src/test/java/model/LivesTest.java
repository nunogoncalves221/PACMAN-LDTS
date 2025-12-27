package model;

import model.entities.Player;
import model.entities.Position;
import model.gameinfo.Lives;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivesTest {

    @Test
    void startsWithThreeLives() {
        Position initial = new Position(0, 0);
        Lives lives = new Lives(initial);

        assertEquals(3, lives.get());
    }

    @Test
    void loseDecreasesLivesAndResetsPlayerPosition() {
        Position initial = new Position(1, 1);
        Player player = new Player(new Position(5, 5));
        Lives lives = new Lives(initial);

        boolean stillAlive = lives.lose(player);

        assertEquals(2, lives.get());
        assertEquals(initial, player.getPosition());
        assertTrue(stillAlive);
    }

    @Test
    void loseReturnsFalseWhenNoLivesLeft() {
        Position initial = new Position(0, 0);
        Player player = new Player(new Position(2, 2));
        Lives lives = new Lives(initial);

        lives.lose(player); // 2
        lives.lose(player); // 1
        lives.lose(player); // 0

        boolean stillAlive = lives.lose(player);

        assertEquals(0, lives.get());
        assertFalse(stillAlive);
    }

    @Test
    void resetRestoresLivesToThree() {
        Position initial = new Position(0, 0);
        Player player = new Player(new Position(2, 2));
        Lives lives = new Lives(initial);

        lives.lose(player);
        lives.reset();

        assertEquals(3, lives.get());
    }
}
