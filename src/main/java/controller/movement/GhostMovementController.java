package controller.movement;

import model.PlayingModel;
import model.Ghost;
import model.Position;
import controller.logic.CollisionController;
import model.ghoststrat.GhostMovementStrategy;

import java.util.ArrayList;
import java.util.List;

public class GhostMovementController {

    private final PlayingModel playingModel;
    private final CollisionController collisionController;
    private GhostMovementStrategy strategy;

    public GhostMovementController(PlayingModel model, CollisionController collisionController, GhostMovementStrategy strategy) {
        this.playingModel = model;
        this.collisionController = collisionController;
        this.strategy = strategy;
    }

    public void moveAllGhosts() {
        for (Ghost g : playingModel.getGhosts()) {
            g.update();
            if (g.isAlive()) {
                moveGhost(g);
            }
        }
    }

    private void moveGhost(Ghost ghost) {
        Position next = strategy.chooseNextPosition(ghost, collisionController);
        ghost.setPosition(next);
    }

    public void setStrategy(GhostMovementStrategy strategy) {
        this.strategy = strategy;
    }
}
