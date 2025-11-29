package controller;

import model.Model;
import model.Position;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PlayerControllerTest {

    @Test
    void canMoveToFreePosition() {
        Model modelMock = Mockito.mock(Model.class);
        PlayerController playerController = new PlayerController(modelMock, null, null);

        Position freePosition = new Position(0, 0);
        Mockito.when(modelMock.isCollidingWithStatic(freePosition)).thenReturn(false);
        Mockito.when(modelMock.isCollidingWithGhost(freePosition)).thenReturn(false);

        boolean result = playerController.canMoveTo(freePosition);

        Assertions.assertTrue(result);
    }

    @Test
    void cannotMoveToPositionWithWall() {
        Model modelMock = Mockito.mock(Model.class);
        PlayerController playerController = new PlayerController(modelMock, null, null);

        Position wallPosition = new Position(1, 1);
        Mockito.when(modelMock.isCollidingWithStatic(wallPosition)).thenReturn(true);

        boolean result = playerController.canMoveTo(wallPosition);

        Assertions.assertFalse(result);
    }

    @Test
    void cannotMoveToPositionWithGhost() {
        Model modelMock = Mockito.mock(Model.class);
        PlayerController playerController = new PlayerController(modelMock, null, null);

        Position ghostPosition = new Position(2, 2);
        Mockito.when(modelMock.isCollidingWithStatic(ghostPosition)).thenReturn(false);
        Mockito.when(modelMock.isCollidingWithGhost(ghostPosition)).thenReturn(true);

        boolean result = playerController.canMoveTo(ghostPosition);

        Assertions.assertFalse(result);
    }
}