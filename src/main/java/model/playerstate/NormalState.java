package model.playerstate;

import model.Player;
import model.Ghost;

public class NormalState implements PlayerState {

    @Override
    public void handleGhostCollision(Player player, Ghost ghost) {
        // die to ghost (default)
    }
}
