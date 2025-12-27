package controller;

import model.PlayingModel;
import model.entities.Player;
import model.entities.Position;
import controller.movement.PlayerMovementController;
import controller.logic.CollisionController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayerMovementTest {

    private PlayingModel model;
    private PlayerMovementController pmc;
    private CollisionController collision;

    @BeforeEach
    void setUp() {
        // Player real
        Player player = new Player(new Position(0, 0));

        // Mock do PlayingModel
        model = Mockito.mock(PlayingModel.class);
        when(model.getPlayer()).thenReturn(player);

        // Mock CollisionController permite sempre mover
        collision = Mockito.mock(CollisionController.class);
        when(collision.canMoveTo(any())).thenReturn(true);

        // PlayerMovementController com mocks
        pmc = new PlayerMovementController(model, collision);
    }

    @Test
    void playerMovesUp() {
        Player player = model.getPlayer();
        pmc.updateDirection(0, -1); // move up
        pmc.movePlayer();
        assertEquals(-1, player.getPosition().getY()); // initial 0 - 1
        assertEquals(0, player.getPosition().getX());
    }

    @Test
    void playerMovesDown() {
        Player player = model.getPlayer();
        pmc.updateDirection(0, 1); // move down
        pmc.movePlayer();
        assertEquals(1, player.getPosition().getY()); // initial 0 + 1
        assertEquals(0, player.getPosition().getX());
    }

    @Test
    void playerMovesLeft() {
        Player player = model.getPlayer();
        pmc.updateDirection(-1, 0); // move left
        pmc.movePlayer();
        assertEquals(-1, player.getPosition().getX()); // initial 0 - 1
        assertEquals(0, player.getPosition().getY());
    }

    @Test
    void playerMovesRight() {
        Player player = model.getPlayer();
        pmc.updateDirection(1, 0); // move right
        pmc.movePlayer();
        assertEquals(1, player.getPosition().getX()); // initial 0 + 1
        assertEquals(0, player.getPosition().getY());
    }

    @Test
    void directionNotUpdatedIfBlocked() {
        // CollisionController bloqueia movimento
        when(collision.canMoveTo(any())).thenReturn(false);
        Player player = model.getPlayer();
        pmc.updateDirection(1, 0); // tenta mover
        pmc.movePlayer();
        assertEquals(0, player.getPosition().getX()); // não se move
        assertEquals(0, player.getPosition().getY());
    }
}
