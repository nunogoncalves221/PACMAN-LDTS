package controller;

import model.Model;
import model.entities.StaticEntity;
import model.entities.Ghost;
import model.entities.Wall;
import model.Position;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.atLeastOnce;

class ControllerTest {

    @Test
    void testCanMoveTo() {
        // Create a mock of the Model
        Model modelMock = mock(Model.class);

        // Create a mock wall with a fixed position
        Wall wall = mock(Wall.class);
        when(wall.getPosition()).thenReturn(new Position(1, 1));
        List<StaticEntity> walls = Arrays.asList(wall);
        when(modelMock.getStaticEntities()).thenReturn(walls);

        // Create a mock ghost with a fixed position
        Ghost ghost = mock(Ghost.class);
        when(ghost.getPosition()).thenReturn(new Position(2, 2));
        List<Ghost> ghosts = Arrays.asList(ghost);
        when(modelMock.getGhosts()).thenReturn(ghosts);

        // Create the Controller with the mocked Model
        Controller controller = new Controller(modelMock, null, null);

        // Test positions
        assertFalse(controller.canMoveTo(new Position(1, 1))); // occupied by wall
        assertFalse(controller.canMoveTo(new Position(2, 2))); // occupied by ghost
        assertTrue(controller.canMoveTo(new Position(0, 0)));  // free position

        // Verify that the Model methods were called at least once
        verify(modelMock, atLeastOnce()).getStaticEntities();
        verify(modelMock, atLeastOnce()).getGhosts();
    }
}
