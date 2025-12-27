package controller.logic;

import model.gameinfo.Lives;
import model.entities.Player;
import model.entities.Position;

public class LifeController {

    private final Lives lives;
    private final Position initialPosition;
    private long lifeLostTime = -1;

    public LifeController(Lives lives, Position initialPosition) {
        this.lives = lives;
        this.initialPosition = initialPosition;
    }

    public boolean loseLife(Player player) {
        boolean stillAlive = lives.lose();
        if (stillAlive) {
            player.setPosition(initialPosition);
            startLifePause();
        }
        return stillAlive;
    }

    private void startLifePause() {
        lifeLostTime = System.currentTimeMillis();
    }

    public boolean isLifePauseActive() {
        return lifeLostTime != -1 &&
                System.currentTimeMillis() - lifeLostTime < 1000;
    }

    public void updateLifePause(Player player) {
        if (lifeLostTime != -1 &&
                System.currentTimeMillis() - lifeLostTime >= 1000) {
            player.reset();
            lifeLostTime = -1;
        }
    }
}
