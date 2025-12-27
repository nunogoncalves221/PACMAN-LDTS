package controller.logic;

import model.entities.Ghost;
import model.gameinfo.Lives;
import model.entities.Player;
import model.entities.Position;

import java.util.List;

public class LifeController {

    private static final long LIFE_PAUSE_DURATION = 1000; // pause duration in ms after losing a life

    private final Lives lives;
    private final Position initialPlayerPosition;
    private long lifeLostTime = -1;

    // initialize with lives and player starting position
    public LifeController(Lives lives, Position initialPlayerPosition) {
        this.lives = lives;
        this.initialPlayerPosition = initialPlayerPosition;
    }

    // lose one life and reset player/ghosts if still alive
    public boolean loseLife(Player player, List<Ghost> ghosts) {
        boolean stillAlive = lives.lose();
        if (stillAlive) {
            startLifePause();
            player.setPosition(initialPlayerPosition);
            for (Ghost g : ghosts) g.reset();
        }
        return stillAlive;
    }

    // start temporary pause after losing a life
    private void startLifePause() {
        lifeLostTime = System.currentTimeMillis();
    }

    // check if the life loss pause is currently active
    public boolean isLifePauseActive() {
        return lifeLostTime != -1 && System.currentTimeMillis() - lifeLostTime < LIFE_PAUSE_DURATION;
    }

    // update the pause and reset positions if pause duration has passed
    public void updateLifePause(Player player, List<Ghost> ghosts) {
        if (lifeLostTime != -1 && System.currentTimeMillis() - lifeLostTime >= LIFE_PAUSE_DURATION) {
            player.reset();
            for (Ghost g : ghosts) g.reset();
            lifeLostTime = -1;
        }
    }
}
