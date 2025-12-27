package model.entities.ghoststrat;

import model.entities.Ghost;
import model.entities.Position;
import controller.logic.CollisionController;

import java.util.ArrayList;
import java.util.List;

public class RandomStrategy implements GhostMovementStrategy {

    private final int[][] directions = { {1,0}, {-1,0}, {0,1}, {0,-1} };

    @Override
    public Position chooseNextPosition(Ghost ghost, CollisionController collisionController) {
        List<int[]> validMoves = new ArrayList<>();
        Position current = ghost.getPosition();

        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            if (!collisionController.isCollidingWithStatic(next)) {
                validMoves.add(d);
            }
        }

        if (validMoves.isEmpty()) return current;

        int[] chosen = validMoves.get((int)(Math.random() * validMoves.size()));
        return current.move(chosen[0], chosen[1]);
    }
}
