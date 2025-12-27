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
        this.lifeController = new LifeController(
                lives,
                playingModel.getPlayer().getPosition()
        );

        this.tunnelController = new TunnelController(playingModel);

        for (Ghost g : playingModel.getGhosts()) {
            char id = g.getId();
            switch (id) {
                case 'b': g.setStrategy(new ForwardBiasStrategy()); break;
                case 'p': g.setStrategy(new FollowStrategy(playingModel)); break;
                case 'i': g.setStrategy(new RandomStrategy()); break;
                case 'c': g.setStrategy(new CowardStrategy(playingModel)); break;
                default: g.setStrategy(new FleeStrategy(playingModel));
            }
            g.setBaseStrategy(g.getStrategy());
        }
    }

    public boolean isPauseRequested() { return pause; }
    public void clearPauseRequest() { pause = false; }
    public boolean shouldExit() { return exit; }

    @Override
    public boolean update(KeyStroke key) {

        if (key != null && key.getKeyType() == KeyType.Escape) {
            pause = true;
            return false;
        }

        if (lifeController.isLifePauseActive()) {
            lifeController.updateLifePause(playingModel.getPlayer(), playingModel.getGhosts());
            return false;
        }

        if (playingModel.getPellets().isEmpty() && playingModel.getPowerPellets().isEmpty()) {
            if (levelClearTime == -1) levelClearTime = System.currentTimeMillis();
            if (System.currentTimeMillis() - levelClearTime >= 1000) {
                playingModel.resetLevel();
                levelClearTime = -1;
            }
            return false;
        }

        inputController.handleInput(key);
        int nextDx = inputController.getNextDx();
        int nextDy = inputController.getNextDy();

        if (!tunnelController.isPlayerInTunnel()) {
            playerMovementController.updateDirection(nextDx, nextDy);
        }

        playerMovementController.movePlayer();
        tunnelController.updatePlayerTunnel();

        Player player = playingModel.getPlayer();
        boolean isPowered = player.getState() instanceof PoweredState;

        if (isPowered && poweredTicksLeft == 0) poweredTicksLeft = 42;
        if (isPowered) poweredTicksLeft--;

        for (Ghost g : playingModel.getGhosts()) {
            if (isPowered) g.setStrategy(new FleeStrategy(playingModel));
            else g.setStrategy(g.getBaseStrategy());
        }

        Ghost ghost = collisionController.getCollidingGhost(player.getPosition());
        if (ghost != null && ghost.isAlive()) {
            if (isPowered) {
                player.collideWithGhost(ghost);
                playingModel.getScore().add(Ghost.score);
                SoundManager.getInstance().playEffect("/sounds/ghost.wav");
            } else {
                if (!lifeController.loseLife(player, playingModel.getGhosts())) {
                    SoundManager.getInstance().playEffect("/sounds/death.wav");
                    exit = true;
                }
                return false;
            }
        }

        ghostMovementController.moveAllGhosts();
        tunnelController.updateGhostTunnels();

        ghost = collisionController.getCollidingGhost(player.getPosition());
        if (ghost != null && ghost.isAlive()) {
            if (isPowered) {
                player.collideWithGhost(ghost);
                playingModel.getScore().add(Ghost.score);
                SoundManager.getInstance().playEffect("/sounds/ghost.wav");
            } else {
                if (!lifeController.loseLife(player, playingModel.getGhosts())) {
                    SoundManager.getInstance().playEffect("/sounds/death.wav");
                    exit = true;
                }
                return false;
            }
        }

        var pellet = collisionController.getCollidingPellet(player.getPosition());
        if (pellet != null) {
            playingModel.getPellets().remove(pellet);
            playingModel.getScore().add(pellet.getValue());
            SoundManager.getInstance().playEffect("/sounds/waka.wav");
        }

        var powerPellet = collisionController.getCollidingPowerPellet(player.getPosition());
        if (powerPellet != null) {
            playingModel.getPowerPellets().remove(powerPellet);
            playingModel.getScore().add(powerPellet.getValue());
            player.setState(new PoweredState(42));
            poweredTicksLeft = 42;
            SoundManager.getInstance().playEffect("/sounds/power.wav");
        }

        player.update();

        for (Ghost g : playingModel.getGhosts()) {
            if (g.isAlive()) g.setPoweredColor(isPowered, poweredTicksLeft);
        }

        return false;
    }
}
