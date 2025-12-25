// JUnit + Mock + PiTest + jqwik
package model.playerstate;

import model.Player;
import model.Ghost;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import static org.mockito.Mockito.*;


class NormalStateTest {

    private NormalState state;
    private Player player;
    private Ghost ghost;

    @BeforeEach
    void setup() {
        state = new NormalState();
        player = mock(Player.class);
        ghost = mock(Ghost.class);
    }

    @Test
    void testHandleGhostCollisionDoesNotThrow() {
        state.handleGhostCollision(player, ghost);
        verifyNoInteractions(player, ghost);
    }

    @Property
    boolean propertyHandleCollisionDoesNotFail(@ForAll int dummy) {
        state.handleGhostCollision(player, ghost);
        return true;
    }
}
