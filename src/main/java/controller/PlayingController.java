package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Player;
import model.PlayingModel;
import model.Lives;
import model.pellets.Pellet;
import model.pellets.PowerPellet;
import model.Ghost;
import model.Position;
import model.playerstate.PoweredState;
import movement.PlayerMovementController;
import movement.GhostMovementController;
import controller.logic.CollisionController;
import controller.logic.InputController;
import model.ghoststrat.ForwardBiasStrategy;
import model.ghoststrat.RandomStrategy;

public class PlayingController extends Controller {

    private final PlayingModel playingModel;
    private final InputController inputController;
    private final CollisionController collisionController;
    private final PlayerMovementController playerMovementController;
    private final GhostMovementController ghostMovementController;
    private int dx = 0;
    private int dy = 0;
    private boolean pause = false;
    private boolean exit = false;

    private long levelClearTime = -1;
    private long lifeLostTime = -1;

    private int poweredTicksLeft = 0;

    // tunnel positions
    private static final Position LEFT_TUNNEL  = new Position(0, 11);
    private static final Position RIGHT_TUNNEL = new Position(23, 11);

    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;
        this.inputController = new InputController();
        this.collisionController = new CollisionController(playingModel);
        this.playerMovementController = new PlayerMovementController(playingModel, collisionController);
        this.ghostMovementController = new GhostMovementController(playingModel, collisionController, new ForwardBiasStrategy());
        this.playingModel.setLives(new Lives(playingModel.getPlayer().getPosition()));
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

        // 1 second pause upon lost life
        if (lifeLostTime != -1) {
            if (System.currentTimeMillis() - lifeLostTime >= 1000) {
                playingModel.getPlayer().reset();
                for (Ghost g : playingModel.getGhosts()) {
                    g.reset();
                }
                lifeLostTime = -1;
            } else {
                return false;
            }
        }

        // 1 second pause upon level completion
        if (playingModel.getPellets().isEmpty() &&
                playingModel.getPowerPellets().isEmpty()) {

            if (levelClearTime == -1) {
                levelClearTime = System.currentTimeMillis();
            }

            if (System.currentTimeMillis() - levelClearTime >= 1000) {
                playingModel.resetLevel();
                levelClearTime = -1;
            }

            return false; // stop everything during freeze time
        }

        inputController.handleInput(key);
        int nextDx = inputController.getNextDx();
        int nextDy = inputController.getNextDy();

        // do not allow direction change while inside tunnel
        if (!isPlayerInTunnel()) {
            playerMovementController.updateDirection(nextDx, nextDy);
        }

        playerMovementController.movePlayer();
        checkPlayerTunnel();

        // check ghost collisions after moving player
        Player player = playingModel.getPlayer();
        boolean isPowered = player.getState() instanceof PoweredState;

        if (isPowered && poweredTicksLeft == 0) {
            poweredTicksLeft = 42;
        }

        if (isPowered) {
            poweredTicksLeft--;
            ghostMovementController.setStrategy(new RandomStrategy());
        } else {
            ghostMovementController.setStrategy(new ForwardBiasStrategy());
            poweredTicksLeft = 0;
        }

        Ghost ghost = collisionController.getCollidingGhost(player.getPosition());
        if (ghost != null && ghost.isAlive()) {
            if (isPowered) {
                player.collideWithGhost(ghost);
                playingModel.getScore().add(Ghost.score);
            } else {
                boolean stillAlive = playingModel.getLives().lose(player);
                if (!stillAlive) {
                    exit = true; // game over
                } else {
                    lifeLostTime = System.currentTimeMillis();
                }
                return false;
            }
        }

        ghostMovementController.moveAllGhosts();
        checkGhostTunnels();

        // check ghost collisions after moving ghosts
        ghost = collisionController.getCollidingGhost(player.getPosition());
        if (ghost != null && ghost.isAlive()) {
            if (isPowered) {
                player.collideWithGhost(ghost);
                playingModel.getScore().add(Ghost.score);
            } else {
                boolean stillAlive = playingModel.getLives().lose(player);
                if (!stillAlive) {
                    exit = true; // game over
                } else {
                    lifeLostTime = System.currentTimeMillis();
                }
                return false;
            }
        }

        Pellet pellet = collisionController.getCollidingPellet(player.getPosition());
        if (pellet != null) {
            playingModel.getPellets().remove(pellet);
            playingModel.getScore().add(pellet.getValue());
        }

        PowerPellet powerPellet = collisionController.getCollidingPowerPellet(player.getPosition());
        if (powerPellet != null) {
            playingModel.getPowerPellets().remove(powerPellet);
            playingModel.getScore().add(powerPellet.getValue());

            // activate power mode
            player.setState(new PoweredState(42)); // 7 seconds (fps * seconds)
            poweredTicksLeft = 42;
        }

        player.update();

        for (Ghost g : playingModel.getGhosts()) {
            if (g.isAlive()) {
                g.setPoweredColor(isPowered, poweredTicksLeft);
            }
        }

        return false;
    }

    // teleport player when it enters a tunnel
    private void checkPlayerTunnel() {
        Position pos = playingModel.getPlayer().getPosition();

        if (pos.equals(LEFT_TUNNEL)) {
            playingModel.getPlayer().setPosition(RIGHT_TUNNEL);
        } else if (pos.equals(RIGHT_TUNNEL)) {
            playingModel.getPlayer().setPosition(LEFT_TUNNEL);
        }
    }

    // teleports ghost when they enter a tunnel
    private void checkGhostTunnels() {
        for (Ghost g : playingModel.getGhosts()) {
            Position pos = g.getPosition();

            if (pos.equals(LEFT_TUNNEL)) {
                g.setPosition(RIGHT_TUNNEL);
            } else if (pos.equals(RIGHT_TUNNEL)) {
                g.setPosition(LEFT_TUNNEL);
            }
        }
    }

    // checks if player is currently inside a tunnel
    private boolean isPlayerInTunnel() {
        Position p = playingModel.getPlayer().getPosition();
        return p.getY() == 11 && (p.getX() == 0 || p.getX() == 23);
    }

    // checks if ghost is currently inside a tunnel
    private boolean isGhostInTunnel(Ghost g) {
        Position p = g.getPosition();
        return p.getY() == 11 && (p.getX() == 0 || p.getX() == 23);
    }
}
