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

class CowardStrategyTest {

    private CowardStrategy strategy;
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

        ghost = new Ghost(new Position(5, 0), TextColor.ANSI.CYAN, 'c');

        strategy = new CowardStrategy(model);
    }

    @Test
    void noValidMovesReturnsSamePosition() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(true);

        Position next = strategy.chooseNextPosition(ghost, collision);

        assertEquals(ghost.getPosition(), next);
    }

    @Test
    void choosesMoveAwayWhenPlayerClose() {
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        int currentDist = ghost.getPosition().distanceTo(player.getPosition());

        boolean movedAway = false;

        for (int i = 0; i < 50; i++) {
            Position next = strategy.chooseNextPosition(ghost, collision);
            int nextDist = next.distanceTo(player.getPosition());

            if (nextDist > currentDist) {
                movedAway = true;
                break;
            }
        }

        assertTrue(movedAway, "Ghost should sometimes move away when player is close");
    }


    @Test
    void choosesMoveTowardWhenPlayerFar() {
        player.setPosition(new Position(20, 20));
        when(collision.isCollidingWithStatic(any(Position.class))).thenReturn(false);

        int currentDist = ghost.getPosition().distanceTo(player.getPosition());
        boolean movedCloser = false;

        for (int i = 0; i < 50; i++) {
            Position next = strategy.chooseNextPosition(ghost, collision);
            int nextDist = next.distanceTo(player.getPosition());

            if (nextDist < currentDist) {
                movedCloser = true;
                break;
            }
        }

        assertTrue(movedCloser);
    }

    @Test
    void lastDirectionIsSet() {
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
