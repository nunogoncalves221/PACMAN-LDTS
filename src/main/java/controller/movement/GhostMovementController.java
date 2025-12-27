package controller.movement;

import model.PlayingModel;
import model.entities.Ghost;
import model.entities.Position;
import controller.logic.CollisionController;

public class GhostMovementController {

    private final PlayingModel playingModel;
    private final CollisionController collisionController;

    public GhostMovementController(PlayingModel model, CollisionController collisionController) {
        this.playingModel = model;
        this.collisionController = collisionController;
    }

    public void moveAllGhosts() {
        for (Ghost g : playingModel.getGhosts()) {
            g.update();
            if (g.isAlive() && g.getStrategy() != null) {
                moveGhost(g);
            }
        }
    }

    private void moveGhost(Ghost ghost) {
        Position next = ghost.getStrategy().chooseNextPosition(ghost, collisionController);
        ghost.setPosition(next);
    }
}
