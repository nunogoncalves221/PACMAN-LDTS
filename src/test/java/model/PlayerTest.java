package model;

import model.entities.Ghost;
import model.entities.Player;
import model.entities.Position;
import model.entities.playerstate.NormalState;
import model.entities.playerstate.PlayerState;
import model.entities.playerstate.PoweredState;
import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayerTest {

    @Test
    void startsAtInitialPosition() {
        Position p = new Position(1, 1);
        Player player = new Player(p);

        assertEquals(p, player.getPosition());
    }

    @Test
    void movesCorrectly() {
        Player player = new Player(new Position(2, 2));
        player.move(1, 0);

        assertEquals(new Position(3, 2), player.getPosition());
    }

    @Property
    boolean movementIsConsistent(@ForAll int dx, @ForAll int dy) {
        Player player = new Player(new Position(0, 0));
        Position initial = player.getPosition();
        player.move(dx, dy);
        Position moved = player.getPosition();
        return moved.getX() == initial.getX() + dx && moved.getY() == initial.getY() + dy;
    }

    @Test
    void resetRestoresInitialPositionAndState() {
        Position start = new Position(5, 5);
        Player player = new Player(start);
        player.move(2, 3);
        player.reset();

        assertEquals(start, player.getPosition());
        assertTrue(player.getState() instanceof NormalState);
    }

    @Test
    void canSetAndGetState() {
        Player player = new Player(new Position(0, 0));
        PlayerState mockState = mock(PlayerState.class);

        player.setState(mockState);
        assertEquals(mockState, player.getState());
    }

    @Test
    void poweredStateUpdateIsDelegated() {
        Player player = new Player(new Position(0, 0));
        PoweredState powered = mock(PoweredState.class);
        player.setState(powered);

        player.update();
        verify(powered).update(player);
    }

    @Test
    void collideWithGhostDelegatesToState() {
        Player player = new Player(new Position(0, 0));
        Ghost ghost = mock(Ghost.class);
        PlayerState state = mock(PlayerState.class);
        player.setState(state);

        player.collideWithGhost(ghost);
        verify(state).handleGhostCollision(player, ghost);
    }
}
