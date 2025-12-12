package controller;

import com.googlecode.lanterna.input.KeyStroke;
import model.PlayingModel;
import model.pellets.Pellet;
import model.pellets.PowerPellet;
import model.Ghost;
import controller.logic.CollisionController;
import controller.logic.InputController;
import movement.PlayerMovementController;
import movement.GhostMovementController;

public class PlayingController extends GameController {

    private final PlayingModel playingModel;

    private final InputController inputController;
    private final CollisionController collisionController;

    private final PlayerMovementController playerMovementController;
    private final GhostMovementController ghostMovementController;

    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;

        this.inputController = new InputController();
        this.collisionController = new CollisionController(playingModel);

        this.playerMovementController = new PlayerMovementController(playingModel, collisionController);
        this.ghostMovementController = new GhostMovementController(playingModel, collisionController);
    }

    public boolean update(KeyStroke key) {
        // exit handling
        if (handleExit(key)) return true;

        // update input
        inputController.handleInput(key);
        int nextDx = inputController.getNextDx();
        int nextDy = inputController.getNextDy();

        // move player
        playerMovementController.updateDirection(nextDx, nextDy);
        playerMovementController.movePlayer();

        // check collision immediately after player moves
        if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) return true;

        // move ghosts
        ghostMovementController.moveAllGhosts();

        // check collisions after ghosts move
        if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) return true;

        // check pellet collision
        Pellet pellet = collisionController.getCollidingPellet(playingModel.getPlayer().getPosition());
        if (pellet != null) {
            playingModel.getPellets().remove(pellet);
            playingModel.getScore().add(pellet.getValue());
        }

        // check power pellet collision
        PowerPellet powerPellet = collisionController.getCollidingPowerPellet(playingModel.getPlayer().getPosition());
        if (powerPellet != null) {
            playingModel.getPowerPellets().remove(powerPellet);
            playingModel.getScore().add(powerPellet.getValue());
        }

        return false;
    }
}
