package controller.movement;

import model.PlayingModel;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;
import controller.logic.CollisionController;

public class PlayerMovementController {

    private final PlayingModel playingModel;
    private final CollisionController collisionController;

    private int dx = 0;
    private int dy = 0;

    public PlayerMovementController(PlayingModel model, CollisionController collisionController) {
        this.playingModel = model;
        this.collisionController = collisionController;
    }

    // update desired direction
    public void updateDirection(int nextDx, int nextDy) {
        Position nextPos = playingModel.getPlayer().getPosition().move(nextDx, nextDy);
        if (collisionController.canMoveTo(nextPos)) {
            dx = nextDx;
            dy = nextDy;
        }
    }

    // move player
    public void movePlayer() {
        Position currentPos = playingModel.getPlayer().getPosition();
        Position newPos = currentPos.move(dx, dy);

        if (collisionController.canMoveTo(newPos)) {
            playingModel.getPlayer().setPosition(newPos);
        } else {
            dx = 0;
            dy = 0;
        }
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }
}
