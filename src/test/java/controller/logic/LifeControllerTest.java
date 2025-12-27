// JUnit + Mock + PiTest
package controller.logic;

import model.gameinfo.Lives;
import model.entities.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class LifeControllerTest {

    private Lives lives;
    private Player player;
    private LifeController controller;

    @BeforeEach
    void setup() {
        lives = mock(Lives.class);
        player = mock(Player.class);
        controller = new LifeController(lives);
    }

    @Test
    void testLoseLifeStillAlive() {
        when(lives.lose(player)).thenReturn(true);
        boolean result = controller.loseLife(player);
        assertTrue(result);
        assertTrue(controller.isLifePauseActive());
    }

    @Test
    void testLoseLifeGameOver() {
        when(lives.lose(player)).thenReturn(false);
        boolean result = controller.loseLife(player);
        assertFalse(result);
        assertFalse(controller.isLifePauseActive());
    }

    @Test
    void testLifePauseActiveAndUpdate() throws InterruptedException {
        when(lives.lose(player)).thenReturn(true);
        controller.loseLife(player);
        assertTrue(controller.isLifePauseActive());

        Thread.sleep(1100);
        controller.updateLifePause(player);

        verify(player).reset();
        assertFalse(controller.isLifePauseActive());
    }

    @Test
    void testUpdateWithoutActivePause() {
        controller.updateLifePause(player);
        verify(player, never()).reset();
    }
}
