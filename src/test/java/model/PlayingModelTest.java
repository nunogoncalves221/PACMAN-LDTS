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
        when(loaderMock.getPlayer()).thenReturn(playerMock);
        when(loaderMock.getGhosts()).thenReturn(List.of());
        when(loaderMock.getWalls()).thenReturn(List.of());
        when(loaderMock.getPellets()).thenReturn(List.of());
        when(loaderMock.getPowerPellets()).thenReturn(List.of());
        model = new PlayingModel(loaderMock, false); // evita loadDefaultMap no construtor
    }

    @Test
    void testConstructorInitialization() {
        assertNotNull(model.getPlayer());
        assertNotNull(model.getGhosts());
        assertNotNull(model.getPellets());
        assertNotNull(model.getPowerPellets());
        assertNotNull(model.getStaticEntities());
        assertNotNull(model.getScore());
        assertNotNull(model.getLives());
    }

    @Test
    void testResetLevelCallsLoader() {
        model.resetLevel();
        verify(loaderMock, times(1)).loadDefaultMap(); // só a chamada do resetLevel
    }

    @Test
    void testGetAndSetLives() {
        Lives newLives = new Lives(model.getPlayer().getPosition());
        model.setLives(newLives);
        assertEquals(newLives, model.getLives());
    }
}
