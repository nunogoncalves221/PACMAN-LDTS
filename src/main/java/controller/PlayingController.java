package controller;

import com.googlecode.lanterna.input.KeyStroke;
import model.PlayingModel;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;

import controller.logic.InputController;
import controller.logic.CollisionController;
import model.pellets.Pellet;
import model.pellets.PowerPellet;

import java.util.ArrayList;
import java.util.List;

public class PlayingController extends GameController {

    private final PlayingModel playingModel;

    // input controller
    private final InputController inputController;

    // collision controller
    private final CollisionController collisionController;

    // current moving direction
    private int dx = 0;
    private int dy = 0;

    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;
        this.inputController = new InputController();
        this.collisionController = new CollisionController(playingModel);
    }

    private final int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1} // possible directions ghost can go
    };

    private void moveGhost(Ghost ghost) {
        List<int[]> validMoves = new ArrayList<>();

        Position current = ghost.getPosition();

        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            // check if move is possible
            if (!collisionController.isCollidingWithStatic(next)) {
                validMoves.add(d);
            }
        }

        if (validMoves.isEmpty()) return;

        // choose possible move at random (for now)
        int[] chosen = validMoves.get((int) (Math.random() * validMoves.size()));

        ghost.setPosition(current.move(chosen[0], chosen[1]));
    }

    public boolean update(KeyStroke key) {
        // exit handling
        if (handleExit(key)) return true;

        // update desired direction
        inputController.handleInput(key);
        int nextDx = inputController.getNextDx();
        int nextDy = inputController.getNextDy();

        Position currentPos = playingModel.getPlayer().getPosition();

        // change direction if possible
        Position nextPos = currentPos.move(nextDx, nextDy);
        if (collisionController.canMoveTo(nextPos)) {
            dx = nextDx;
            dy = nextDy;
        }

        // move in current direction if possible
        Position newPos = currentPos.move(dx, dy);
        if (collisionController.canMoveTo(newPos)) {
            playingModel.getPlayer().setPosition(newPos);
        } else {
            // stop if hitting a wall
            dx = 0;
            dy = 0;
        }

        if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
            return true; // end game
        }

        for (Ghost g : playingModel.getGhosts()) {
            moveGhost(g);
            // check collisions after moving ghosts to avoid the player just passing through them
            if (collisionController.isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
                return true; // end game
            }
        }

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
