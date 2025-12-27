package model.entities.playerstate;

import model.entities.Player;
import model.entities.Ghost;

public interface PlayerState {

    void handleGhostCollision(Player player, Ghost ghost);
}
