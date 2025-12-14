package model.ghoststrat;

import model.Ghost;
import controller.logic.CollisionController;
import model.Position;

public interface GhostMovementStrategy {
    Position chooseNextPosition(Ghost ghost, CollisionController collisionController);
}
