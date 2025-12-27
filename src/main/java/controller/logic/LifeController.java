package controller.logic;

import model.gameinfo.Lives;
import model.entities.Player;

public class LifeController {

    private final Lives lives;
    private long lifeLostTime = -1;

    public LifeController(Lives lives) {
        this.lives = lives;
    }

    public boolean loseLife(Player player) {
        boolean stillAlive = lives.lose(player);
        if (stillAlive) {
            startLifePause();
        }
        return stillAlive;
    }

    private void startLifePause() {
        lifeLostTime = System.currentTimeMillis();
    }

    public boolean isLifePauseActive() {
        return lifeLostTime != -1 && (System.currentTimeMillis() - lifeLostTime < 1000);
    }

    public void updateLifePause(Player player) {
        if (lifeLostTime != -1 && System.currentTimeMillis() - lifeLostTime >= 1000) {
            player.reset();
            lifeLostTime = -1;
        }
    }
}
