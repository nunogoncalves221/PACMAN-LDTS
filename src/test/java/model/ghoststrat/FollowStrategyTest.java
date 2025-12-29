package model.entities.ghoststrat;

import com.googlecode.lanterna.TextColor;
import controller.logic.CollisionController;
import model.PlayingModel;
import model.entities.Ghost;
import model.entities.Player;
import model.entities.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class FollowStrategyTest {

    private FollowStrategy strategy;
    private Ghost ghost;
    private Player player;
    private PlayingModel model;
    private CollisionController collision;

    @BeforeEach
    void setup() {
        model = mock(PlayingModel.class);
        collision = mock(CollisionController.class);

        player = new Player(new Position(5, 5));
        when(model.getPlayer()).thenReturn(player);

        ghost = new Ghost(new Position(0, 0), TextColor.ANSI.GREEN, 'f');

        strategy = new FollowStrategy(model);
    }

    @Test
    void noValidMovesReturnsSamePosition() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(true);

        Position next = strategy.chooseNextPosition(ghost, collision);

        assertEquals(ghost.getPosition(), next);
    }

    @Test
    void choosesMoveTowardsPlayer() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        Position next = strategy.chooseNextPosition(ghost, collision);

        int currentDist = ghost.getPosition().distanceTo(player.getPosition());
        int nextDist = next.distanceTo(player.getPosition());

        assertTrue(nextDist <= currentDist);
    }

    @Test
    void lastDirectionIsSetAfterMove() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        strategy.chooseNextPosition(ghost, collision);

        assertNotNull(ghost.getLastDirection());
    }

    @Test
    void returnedPositionIsOneStepAway() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        Position next = strategy.chooseNextPosition(ghost, collision);

        int dx = Math.abs(next.getX() - ghost.getPosition().getX());
        int dy = Math.abs(next.getY() - ghost.getPosition().getY());

        assertEquals(1, dx + dy);
    }
}
