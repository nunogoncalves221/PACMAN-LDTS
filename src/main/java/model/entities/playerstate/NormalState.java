package model.entities.playerstate;

import model.entities.Player;
import model.entities.Ghost;

public class NormalState implements PlayerState {

    @Override
    public void handleGhostCollision(Player player, Ghost ghost) {
        // die to ghost (default)
    }
}
