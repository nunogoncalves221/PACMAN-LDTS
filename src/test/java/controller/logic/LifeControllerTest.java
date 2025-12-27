package controller.logic;

import model.gameinfo.Lives;
import model.entities.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LifeControllerTest {

    private LifeController controller;
    private Lives lives;
    private Position initial;

    @BeforeEach
    void setUp() {
        lives = new Lives(); // construtor sem argumentos
        initial = new Position(0, 0);
        controller = new LifeController(lives, initial);
    }

    @Test
    void testLivesStartAtThree() {
        assertEquals(3, lives.get(), "Lives should start at 3");
    }

    @Test
    void testLoseDecreasesLives() {
        boolean stillAlive = lives.lose();
        assertEquals(2, lives.get(), "Lives should decrease by 1");
        assertTrue(stillAlive, "Should still be alive after losing 1 life");
    }

    @Test
    void testLoseReturnsFalseAtZero() {
        // Perde todas as vidas
        lives.lose(); // 2
        lives.lose(); // 1
        lives.lose(); // 0

        boolean stillAlive = lives.lose(); // tenta perder de novo
        assertEquals(0, lives.get(), "Lives should remain at 0");
        assertFalse(stillAlive, "Should be dead when lives reach 0");
    }

    @Test
    void testResetRestoresLives() {
        lives.lose(); // 2
        lives.reset();
        assertEquals(3, lives.get(), "Lives should reset to 3");
    }
}
