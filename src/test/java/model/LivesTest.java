package model;

import model.entities.Position;
import model.gameinfo.Lives;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LivesTest {

    private Position initial;
    private Lives lives;

    @BeforeEach
    void setUp() {
        // Inicializações
        initial = new Position(0, 0);
        lives = new Lives(); // construtor sem argumentos
    }

    @Test
    void startsWithThreeLives() {
        assertEquals(3, lives.get(), "Lives should start at 3");
    }

    @Test
    void loseDecreasesLives() {
        boolean stillAlive = lives.lose();

        assertEquals(2, lives.get(), "Lives should decrease by 1");
        assertTrue(stillAlive, "Should still be alive");
    }

    @Test
    void loseReturnsFalseWhenNoLivesLeft() {
        // Perde todas as vidas
        lives.lose(); // 2
        lives.lose(); // 1
        lives.lose(); // 0

        boolean stillAlive = lives.lose();

        assertEquals(0, lives.get(), "Lives should remain at 0");
        assertFalse(stillAlive, "Should be dead");
    }

    @Test
    void resetRestoresLivesToThree() {
        lives.lose(); // 2
        lives.reset();

        assertEquals(3, lives.get(), "Lives should reset to 3");
    }
}
