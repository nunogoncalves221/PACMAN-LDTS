package controller.logic;

import model.Lives;
import model.Player;

public class LifeController {

    private final Lives lives;
    private long lifeLostTime = -1;

    public LifeController(Lives lives) {
        this.lives = lives;
    }

    public boolean loseLife(Player player) {
        boolean stillAlive = lives.lose(player);
        if (stillAlive) {
            lifeLostTime = System.currentTimeMillis();
        }
        return stillAlive;
    }

    public boolean updateLifePause(Player player) {
        if (lifeLostTime != -1) {
            if (System.currentTimeMillis() - lifeLostTime >= 1000) {
                player.reset();
                lifeLostTime = -1;
                return false;
            } else {
                return true;
            }
        }
        return false;
    }
}
