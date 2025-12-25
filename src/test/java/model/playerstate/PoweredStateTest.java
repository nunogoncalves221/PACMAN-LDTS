// JUnit + Mock + PiTest + jqwik
package model.playerstate;

import model.Player;
import model.Ghost;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PoweredStateTest {

    private PoweredState state;
    private Player player;
    private Ghost ghost;

    @BeforeEach
    void setup() {
        player = mock(Player.class);
        ghost = mock(Ghost.class);
        state = new PoweredState(2);
    }

    @Test
    void testHandleGhostCollisionKillsGhost() {
        state.handleGhostCollision(player, ghost);
        verify(ghost).die();
    }

    @Test
    void testUpdateTransitionsToNormal() {
        state.update(player);
        state.update(player);
        verify(player).setState(any(NormalState.class));
    }

    @Property
    boolean propertyUpdateWithShortDuration(@ForAll("smallDuration") int duration) {
        duration = Math.max(1, Math.min(5, duration));
        PoweredState s = new PoweredState(duration);
        Player p = mock(Player.class);
        for (int i = 0; i < duration; i++) {
            s.update(p);
        }
        s.update(p);
        verify(p, atLeastOnce()).setState(any(NormalState.class));
        return true;
    }

    @Provide
    Arbitrary<Integer> smallDuration() {
        return Arbitraries.integers().between(1, 5);
    }
}
