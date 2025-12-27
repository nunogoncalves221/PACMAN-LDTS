package model.entities.ghoststrat;

import model.entities.Ghost;
import model.entities.Position;
import controller.logic.CollisionController;
import model.PlayingModel;

import java.util.ArrayList;
import java.util.List;

public class FollowStrategy implements GhostMovementStrategy {

    private final int[][] directions = { {1,0}, {-1,0}, {0,1}, {0,-1} };
    private final double followChance = 0.8;
    private final PlayingModel model;

    public FollowStrategy(PlayingModel model) {
        this.model = model;
    }

    @Override
    public Position chooseNextPosition(Ghost ghost, CollisionController collisionController) {
        Position current = ghost.getPosition();
        int[] lastDir = ghost.getLastDirection();
        Position playerPos = model.getPlayer().getPosition();

        List<int[]> validMoves = new ArrayList<>();
        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            if (!collisionController.isCollidingWithStatic(next)) {
                validMoves.add(d);
            }
        }

        if (validMoves.isEmpty()) return current;

        if (Math.random() < followChance) {
            int[] bestDir = null;
            int bestDist = Integer.MAX_VALUE;
            for (int[] d : validMoves) {
                Position next = current.move(d[0], d[1]);
                int dist = next.distanceTo(playerPos);
                if (dist < bestDist) {
                    bestDist = dist;
                    bestDir = d;
                }
            }
            ghost.setLastDirection(bestDir);
            return current.move(bestDir[0], bestDir[1]);
        } else {
            int[] randomDir = validMoves.get((int)(Math.random() * validMoves.size()));
            ghost.setLastDirection(randomDir);
            return current.move(randomDir[0], randomDir[1]);
        }
    }
}
