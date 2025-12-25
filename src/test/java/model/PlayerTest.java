// JUnit + jqwik
package model;

import net.jqwik.api.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayerTest {

    @Test
    void playerStartsAtInitialPosition() {
        Position p = new Position(1, 1);
        Player player = new Player(p);

        assertEquals(p, player.getPosition());
    }

    @Test
    void playerMovesCorrectly() {
        Player player = new Player(new Position(2, 2));
        player.move(1, 0);

        assertEquals(new Position(3, 2), player.getPosition());
    }

    @Property
    boolean testPlayerMovement(@ForAll int dx, @ForAll int dy) {
        Player player = new Player(new Position(0, 0));
        Position initial = player.getPosition();
        player.move(dx, dy);
        Position moved = player.getPosition();
        return moved.getX() == initial.getX() + dx && moved.getY() == initial.getY() + dy;
    }

    @Test
    void testReset() {
        Position start = new Position(5, 5);
        Player player = new Player(start);
        player.move(2, 3);
        player.reset();

        assertEquals(start, player.getPosition());
        assertTrue(player.getState() instanceof model.playerstate.NormalState);
    }

    @Test
    void testSetAndGetState() {
        Player player = new Player(new Position(0, 0));
        model.playerstate.PlayerState mockState = mock(model.playerstate.PlayerState.class);

        player.setState(mockState);
        assertEquals(mockState, player.getState());
    }

    @Test
    void testUpdatePoweredState() {
        Player player = new Player(new Position(0, 0));
        model.playerstate.PoweredState powered = mock(model.playerstate.PoweredState.class);
        player.setState(powered);

        player.update();
        verify(powered).update(player);
    }

    @Test
    void testCollideWithGhost() {
        Player player = new Player(new Position(0, 0));
        Ghost ghost = mock(Ghost.class);
        model.playerstate.PlayerState state = mock(model.playerstate.PlayerState.class);
        player.setState(state);

        player.collideWithGhost(ghost);
        verify(state).handleGhostCollision(player, ghost);
    }
}
