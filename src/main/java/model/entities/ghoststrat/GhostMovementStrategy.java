package model.entities.ghoststrat;

import model.entities.Ghost;
import controller.logic.CollisionController;
import model.entities.Position;

public interface GhostMovementStrategy {
    Position chooseNextPosition(Ghost ghost, CollisionController collisionController);
}
