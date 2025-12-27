package controller.logic;

import model.entities.Ghost;
import model.gameinfo.Lives;
import model.entities.Player;
import model.entities.Position;

import java.util.List;

public class LifeController {

    private final Lives lives;
    private final Position initialPlayerPosition;
    private long lifeLostTime = -1;

    public LifeController(Lives lives, Position initialPlayerPosition) {
        this.lives = lives;
        this.initialPlayerPosition = initialPlayerPosition;
    }

    public boolean loseLife(Player player, List<Ghost> ghosts) {
        boolean stillAlive = lives.lose();
        if (stillAlive) {
            startLifePause();
            player.setPosition(initialPlayerPosition);
            for (Ghost g : ghosts) {
                g.reset();
            }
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

    public void updateLifePause(Player player, List<Ghost> ghosts) {
        if (lifeLostTime != -1 &&
                System.currentTimeMillis() - lifeLostTime >= 1000) {

            player.reset();
            for (Ghost g : ghosts) {
                g.reset();
            }
            lifeLostTime = -1;
        }
    }
}
