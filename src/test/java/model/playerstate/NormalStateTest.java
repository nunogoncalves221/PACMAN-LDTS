// JUnit + Mock + PiTest + jqwik
package model.playerstate;

import model.entities.Player;
import model.entities.Ghost;
import model.entities.playerstate.NormalState;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import static org.mockito.Mockito.*;

class NormalStateTest {

    @Test
    void testHandleGhostCollisionDoesNotThrow() {
        Player player = mock(Player.class);
        Ghost ghost = mock(Ghost.class);
        NormalState state = new NormalState();
        state.handleGhostCollision(player, ghost);
        verifyNoInteractions(player, ghost);
    }

    @Property
    boolean propertyHandleCollisionDoesNotFail(@ForAll int dummy) {
        Player player = mock(Player.class);
        Ghost ghost = mock(Ghost.class);
        NormalState state = new NormalState();
        state.handleGhostCollision(player, ghost);
        return true;
    }
}
