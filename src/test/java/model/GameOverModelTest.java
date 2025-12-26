// JUnit, Pitest

package model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameOverModelTest {

    @Test
    void testGetScoreAndOptions() {
        GameOverModel gameOverModel = new GameOverModel(100);
        assertEquals(100, gameOverModel.getScore());

        List<String> options = gameOverModel.getOptions();
        assertNotNull(options);
        assertEquals(2, options.size());
        assertTrue(options.contains("Retry"));
        assertTrue(options.contains("Menu"));
    }
}
