package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.logic.CollisionController;
import controller.logic.InputController;
import controller.logic.LifeController;
import controller.logic.TunnelController;
import controller.movement.PlayerMovementController;
import controller.movement.GhostMovementController;
import model.*;
import model.entities.Ghost;
import model.entities.Player;
import model.entities.ghoststrat.*;
import model.gameinfo.Lives;
import model.entities.playerstate.PoweredState;
import audio.SoundManager;

public class PlayingController extends Controller {

    private final PlayingModel playingModel;
    private final InputController inputController;
    private final CollisionController collisionController;
    private final PlayerMovementController playerMovementController;
    private final GhostMovementController ghostMovementController;
    private final LifeController lifeController;
    private final TunnelController tunnelController;

    private boolean pause = false;
    private boolean exit = false;
    private long levelClearTime = -1;
    private int poweredTicksLeft = 0;

    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;
        this.inputController = new InputController();
        this.collisionController = new CollisionController(playingModel);
        this.playerMovementController = new PlayerMovementController(playingModel, collisionController);
        this.ghostMovementController = new GhostMovementController(playingModel, collisionController);

        Lives lives = new Lives();
        playingModel.setLives(lives);
        this.lifeController = new LifeController(lives, playingModel.getPlayer().getPosition());
        this.tunnelController = new TunnelController(playingModel);

        // initialize ghost strategies based on their id
        for (Ghost g : playingModel.getGhosts()) {
            char id = g.getId();
            switch (id) {
                case 'b': g.setStrategy(new ForwardBiasStrategy()); break;
                case 'p': g.setStrategy(new FollowStrategy(playingModel)); break;
                case 'i': g.setStrategy(new RandomStrategy()); break;
                case 'c': g.setStrategy(new CowardStrategy(playingModel)); break;
                default: g.setStrategy(new FleeStrategy(playingModel));
            }
            g.setBaseStrategy(g.getStrategy()); // store original strategy for later
        }
    }

    public boolean isPauseRequested() { return pause; }
    public void clearPauseRequest() { pause = false; }
    public boolean shouldExit() { return exit; }

    @Override
    public boolean update(KeyStroke key) {
        handlePause(key);

        // skip update if player is in life pause
        if (lifeController.isLifePauseActive()) {
            lifeController.updateLifePause(playingModel.getPlayer(), playingModel.getGhosts());
            return false;
        }

        // check if level is cleared (no more pellets)
        if (checkLevelClear()) return false;

        // handle player input and movement
        inputController.handleInput(key);
        updatePlayerMovement();

        Player player = playingModel.getPlayer();
        boolean isPowered = player.getState() instanceof PoweredState;

        // update ghost strategies depending on whether player is powered
        updateGhostStrategies(isPowered);

        // handle collisions with ghosts
        handleCollisions(player, isPowered);

        // move all ghosts and handle tunnel teleportation
        ghostMovementController.moveAllGhosts();
        tunnelController.updateGhostTunnels();

        // check collisions after ghosts move
        handleCollisions(player, isPowered);

        // handle pellet and power-pellet collisions
        updatePellets(player);

        // update player state
        player.update();

        // update ghost colors depending on power mode
        updateGhostColors(isPowered);

        return false;
    }

    // ---------------- private helper methods ----------------

    private void handlePause(KeyStroke key) {
        // pause game if escape is pressed
        if (key != null && key.getKeyType() == KeyType.Escape) pause = true;
    }

    private boolean checkLevelClear() {
        // check if all pellets are eaten
        if (playingModel.getPellets().isEmpty() && playingModel.getPowerPellets().isEmpty()) {
            if (levelClearTime == -1) levelClearTime = System.currentTimeMillis();
            // wait 1 second before resetting level
            if (System.currentTimeMillis() - levelClearTime >= 1000) {
                playingModel.resetLevel();
                levelClearTime = -1;
            }
            return true;
        }
        return false;
    }

    private void updatePlayerMovement() {
        // get intended direction from input
        int nextDx = inputController.getNextDx();
        int nextDy = inputController.getNextDy();

        // only update direction if player is not in tunnel
        if (!tunnelController.isPlayerInTunnel()) {
            playerMovementController.updateDirection(nextDx, nextDy);
        }

        // move player and handle tunnel teleport
        playerMovementController.movePlayer();
        tunnelController.updatePlayerTunnel();
    }

    private void updateGhostStrategies(boolean isPowered) {
        if (isPowered) {
            if (poweredTicksLeft == 0) poweredTicksLeft = 42;
            poweredTicksLeft--;
            for (Ghost g : playingModel.getGhosts()) {
                g.setStrategy(new FleeStrategy(playingModel)); // all ghosts flee
            }
        } else {
            poweredTicksLeft = 0;
            for (Ghost g : playingModel.getGhosts()) {
                g.setStrategy(g.getBaseStrategy()); // revert to original strategy
            }
        }
    }

    private void handleCollisions(Player player, boolean isPowered) {
        // check if player collides with any ghost
        Ghost ghost = collisionController.getCollidingGhost(player.getPosition());
        if (ghost != null && ghost.isAlive()) {
            if (isPowered) {
                player.collideWithGhost(ghost);
                playingModel.getScore().add(Ghost.score);
                SoundManager.getInstance().playEffect("/sounds/ghost.wav");
            } else {
                // player loses life if not powered
                if (!lifeController.loseLife(player, playingModel.getGhosts())) {
                    SoundManager.getInstance().playEffect("/sounds/death.wav");
                    exit = true;
                }
            }
        }
    }

    private void updatePellets(Player player) {
        // check for pellet collision
        var pellet = collisionController.getCollidingPellet(player.getPosition());
        if (pellet != null) {
            playingModel.getPellets().remove(pellet);
            playingModel.getScore().add(pellet.getValue());
            SoundManager.getInstance().playEffect("/sounds/waka.wav");
        }

        // check for power pellet collision
        var powerPellet = collisionController.getCollidingPowerPellet(player.getPosition());
        if (powerPellet != null) {
            playingModel.getPowerPellets().remove(powerPellet);
            playingModel.getScore().add(powerPellet.getValue());
            player.setState(new PoweredState(42));
            poweredTicksLeft = 42;
            SoundManager.getInstance().playEffect("/sounds/power.wav");
        }
    }

    private void updateGhostColors(boolean isPowered) {
        // update ghost colors based on powered mode
        for (Ghost g : playingModel.getGhosts()) {
            if (g.isAlive()) g.setPoweredColor(isPowered, poweredTicksLeft);
        }
    }
}
