package model;

import model.entities.Player;
import model.entities.Position;
import model.gameinfo.Lives;
import model.map.MapLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayingModelTest {

    private PlayingModel model;
    private MapLoader loaderMock;
    private Player playerMock;

    @BeforeEach
    void setUp() {
        loaderMock = mock(MapLoader.class);
        playerMock = new Player(new Position(0, 0));

        // Mock map loader to provide empty lists and a player
        when(loaderMock.getPlayer()).thenReturn(playerMock);
        when(loaderMock.getGhosts()).thenReturn(List.of());
        when(loaderMock.getWalls()).thenReturn(List.of());
        when(loaderMock.getPellets()).thenReturn(List.of());
        when(loaderMock.getPowerPellets()).thenReturn(List.of());

        // Avoid loading default map in constructor
        model = new PlayingModel(loaderMock, false);
    }

    @Test
    void constructorInitializesAllFields() {
        // Check that all main fields are initialized
        assertNotNull(model.getPlayer());
        assertNotNull(model.getGhosts());
        assertNotNull(model.getPellets());
        assertNotNull(model.getPowerPellets());
        assertNotNull(model.getStaticEntities());
        assertNotNull(model.getScore());
        assertNotNull(model.getLives());
    }

    @Test
    void resetLevelDelegatesToLoader() {
        // resetLevel should call loadDefaultMap on the loader
        model.resetLevel();
        verify(loaderMock, times(1)).loadDefaultMap();
    }

    @Test
    void canSetAndGetLives() {
        // Test setter and getter for Lives
        Lives newLives = new Lives();
        model.setLives(newLives);
        assertEquals(newLives, model.getLives());
    }
}
