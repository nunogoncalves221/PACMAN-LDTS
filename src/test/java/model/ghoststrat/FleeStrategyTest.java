package model.entities.ghoststrat;

import controller.logic.CollisionController;
import model.PlayingModel;
import model.entities.Ghost;
import model.entities.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FleeStrategyTest {

    private PlayingModel model;
    private CollisionController collisionController;
    private Ghost ghost;
    private Position ghostPos;
    private Position playerPos;

    @BeforeEach
    void setup() {
        model = mock(PlayingModel.class);
        collisionController = mock(CollisionController.class);
        ghost = mock(Ghost.class);

        ghostPos = new Position(5, 5);
        playerPos = new Position(2, 2);

        when(ghost.getPosition()).thenReturn(ghostPos);
        when(model.getPlayer()).thenReturn(mock(model.entities.Player.class));
        when(model.getPlayer().getPosition()).thenReturn(playerPos);
        when(collisionController.isCollidingWithStatic(any())).thenReturn(false);
    }

    @Test
    void shouldStayInPlaceWhenNoValidMoves() {
        when(collisionController.isCollidingWithStatic(any())).thenReturn(true);

        FleeStrategy strategy = new FleeStrategy(model);
        Position next = strategy.chooseNextPosition(ghost, collisionController);

        assertEquals(ghostPos, next);
        verify(ghost, never()).setLastDirection(any());
    }

    @Test
    void shouldAlwaysMoveOneStep() {
        FleeStrategy strategy = new FleeStrategy(model);
        Position next = strategy.chooseNextPosition(ghost, collisionController);

        int dist = ghostPos.distanceTo(next);
        assertEquals(1, dist);
    }

    @Test
    void shouldSetLastDirection() {
        FleeStrategy strategy = new FleeStrategy(model);
        strategy.chooseNextPosition(ghost, collisionController);

        verify(ghost).setLastDirection(any());
    }

    @Test
    void shouldChooseFarthestPositionWhenFleeChanceIsOne() throws Exception {
        FleeStrategy strategy = new FleeStrategy(model);

        Field fleeChance = FleeStrategy.class.getDeclaredField("fleeChance");
        fleeChance.setAccessible(true);
        fleeChance.set(strategy, 1.0);

        Position next = strategy.chooseNextPosition(ghost, collisionController);

        int currentDist = ghostPos.distanceTo(playerPos);
        int nextDist = next.distanceTo(playerPos);

        assertTrue(nextDist > currentDist);
    }

    @Test
    void shouldNeverChooseCollidingPosition() {
        when(collisionController.isCollidingWithStatic(argThat(p ->
                p.equals(ghostPos.move(1, 0))
        ))).thenReturn(true);

        FleeStrategy strategy = new FleeStrategy(model);
        Position next = strategy.chooseNextPosition(ghost, collisionController);

        assertNotEquals(ghostPos.move(1, 0), next);
    }
}
