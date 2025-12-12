package model.playerstate;

import model.Player;
import model.Ghost;

public interface PlayerState {

    void handleGhostCollision(Player player, Ghost ghost);
}
