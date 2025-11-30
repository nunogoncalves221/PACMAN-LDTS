package model;

import model.factory.GhostFactory;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class MapLoaderFactoryMockTest {

    @Test
    void mapLoaderUsesGhostFactory() {

        Ghost fakeGhost = new Ghost(new Position(1, 1));
        List<Ghost> mockList = List.of(fakeGhost);

        try (MockedConstruction<GhostFactory> mocked = mockConstruction(
                GhostFactory.class,
                (factoryMock, context) -> {
                    when(factoryMock.createDefaultGhosts()).thenReturn(mockList);
                }
        )) {
            MapLoader loader = new MapLoader();
            loader.loadDefaultMap();

            assertEquals(1, loader.getGhosts().size());
            assertEquals(fakeGhost, loader.getGhosts().get(0));

            assertEquals(1, mocked.constructed().size());
        }
    }
}
