// JUnit + Mock + PiTest
package model.ghoststrat;

import com.googlecode.lanterna.TextColor;
import model.entities.Ghost;
import model.entities.Position;
import controller.logic.CollisionController;
import model.entities.ghoststrat.RandomStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class RandomStrategyTest {

    private RandomStrategy strategy;
    private Ghost ghost;
    private CollisionController collisionController;

    @BeforeEach
    void setup() {
        strategy = new RandomStrategy();
        ghost = new Ghost(new Position(5,5), TextColor.ANSI.RED, 'r');
        collisionController = mock(CollisionController.class);
    }


    @Test
    void testChooseNextPositionNoValidMoves() {
        when(collisionController.isCollidingWithStatic(any(Position.class))).thenReturn(true);
        Position next = strategy.chooseNextPosition(ghost, collisionController);
        assertEquals(ghost.getPosition(), next);
    }

    @Test
    void testChooseNextPositionSomeValidMoves() {
        when(collisionController.isCollidingWithStatic(any(Position.class)))
                .thenAnswer(invocation -> {
                    Position pos = invocation.getArgument(0);
                    // bloqueia a esquerda e cima, permite direita e baixo
                    return (pos.getX() < 5 || pos.getY() < 5);
                });
        Position next = strategy.chooseNextPosition(ghost, collisionController);
        int dx = next.getX() - ghost.getPosition().getX();
        int dy = next.getY() - ghost.getPosition().getY();
        boolean validMove = (dx == 1 && dy == 0) || (dx == 0 && dy == 1);
        assertTrue(validMove);
    }
}
