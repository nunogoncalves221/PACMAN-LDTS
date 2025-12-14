package model.playerstate;

import model.Player;
import model.Ghost;

public class PoweredState implements PlayerState {

    private int timer;

    public PoweredState(int duration) {
        this.timer = duration;
    }

    @Override
    public void handleGhostCollision(Player player, Ghost ghost) {
        ghost.die();
    }

    public void update(Player player) {
        timer--;
        if (timer <= 0) {
            player.setState(new NormalState());
        }
    }
}
