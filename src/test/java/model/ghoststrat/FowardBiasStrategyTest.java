package model.entities.ghoststrat;

import com.googlecode.lanterna.TextColor;
import controller.logic.CollisionController;
import model.entities.Ghost;
import model.entities.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class ForwardBiasStrategyTest {

    private ForwardBiasStrategy strategy;
    private Ghost ghost;
    private CollisionController collision;

    @BeforeEach
    void setup() {
        strategy = new ForwardBiasStrategy();
        ghost = new Ghost(new Position(0, 0), TextColor.ANSI.MAGENTA, 'f');
        collision = mock(CollisionController.class);
    }

    @Test
    void noValidMovesReturnsSamePosition() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(true);

        Position next = strategy.chooseNextPosition(ghost, collision);

        assertEquals(ghost.getPosition(), next);
    }

    @Test
    void returnedPositionIsOneStepAway() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        Position next = strategy.chooseNextPosition(ghost, collision);

        int dx = Math.abs(next.getX() - ghost.getPosition().getX());
        int dy = Math.abs(next.getY() - ghost.getPosition().getY());

        assertEquals(1, dx + dy);
    }

    @Test
    void lastDirectionIsSetAfterMove() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        strategy.chooseNextPosition(ghost, collision);

        assertNotNull(ghost.getLastDirection());
    }

    @Test
    void keepsForwardWhenPossible() {
        // Simulate collision-free environment
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        // Set initial last direction
        ghost.setLastDirection(new int[]{1, 0});

        // Call multiple times to increase chance of forward move
        boolean movedForward = false;
        for (int i = 0; i < 10; i++) {
            Position next = strategy.chooseNextPosition(ghost, collision);
            int[] dir = ghost.getLastDirection();
            if (dir[0] == 1 && dir[1] == 0) {
                movedForward = true;
                break;
            }
        }

        assertTrue(movedForward, "Ghost should continue forward at least once");
    }
}
