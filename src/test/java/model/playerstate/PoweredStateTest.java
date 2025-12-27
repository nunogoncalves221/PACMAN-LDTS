// JUnit + Mock + PiTest + jqwik
package model.playerstate;

import model.entities.Player;
import model.entities.Ghost;
import model.entities.playerstate.NormalState;
import model.entities.playerstate.PoweredState;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import static org.mockito.Mockito.*;

class PoweredStateTest {

    @Test
    void testHandleGhostCollisionKillsGhost() {
        Player player = mock(Player.class);
        Ghost ghost = mock(Ghost.class);
        PoweredState state = new PoweredState(2);
        state.handleGhostCollision(player, ghost);
        verify(ghost).die();
    }

    @Test
    void testUpdateTransitionsToNormal() {
        Player player = mock(Player.class);
        PoweredState state = new PoweredState(2);
        state.update(player);
        state.update(player);
        verify(player).setState(any(NormalState.class));
    }

    @Property
    boolean propertyUpdateWithShortDuration(@ForAll("smallDuration") int duration) {
        duration = Math.max(1, Math.min(5, duration));
        Player player = mock(Player.class);
        PoweredState state = new PoweredState(duration);
        for (int i = 0; i < duration; i++) {
            state.update(player);
        }
        state.update(player);
        verify(player, atLeastOnce()).setState(any(NormalState.class));
        return true;
    }

    @Provide
    Arbitrary<Integer> smallDuration() {
        return Arbitraries.integers().between(1, 5);
    }
}
