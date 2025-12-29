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
        lives = new Lives();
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
        lives.lose(); // 2
        lives.lose(); // 1
        lives.lose(); // 0

        // try to lose all lives again

        boolean stillAlive = lives.lose();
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
