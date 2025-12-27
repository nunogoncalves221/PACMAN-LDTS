package model.entities.ghoststrat;

import model.entities.Ghost;
import model.entities.Position;
import controller.logic.CollisionController;
import model.PlayingModel;

import java.util.ArrayList;
import java.util.List;

public class CowardStrategy implements GhostMovementStrategy {

    private final int[][] directions = { {1,0}, {-1,0}, {0,1}, {0,-1} };
    private static final int FEAR_DISTANCE = 5;
    private final double logicChance = 0.5;
    private final PlayingModel model;

    public CowardStrategy(PlayingModel model) {
        this.model = model;
    }

    @Override
    public Position chooseNextPosition(Ghost ghost, CollisionController collisionController) {
        Position current = ghost.getPosition();
        Position playerPos = model.getPlayer().getPosition();

        List<int[]> validMoves = new ArrayList<>();
        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            if (!collisionController.isCollidingWithStatic(next)) validMoves.add(d);
        }

        if (validMoves.isEmpty()) return current;

        int[] chosen;
        if (Math.random() < logicChance) {
            int dist = current.distanceTo(playerPos);
            if (dist <= FEAR_DISTANCE) {
                int maxDist = -1;
                chosen = validMoves.get(0);
                for (int[] d : validMoves) {
                    Position next = current.move(d[0], d[1]);
                    int nextDist = next.distanceTo(playerPos);
                    if (nextDist > maxDist) {
                        maxDist = nextDist;
                        chosen = d;
                    }
                }
            } else {
                int minDist = Integer.MAX_VALUE;
                chosen = validMoves.get(0);
                for (int[] d : validMoves) {
                    Position next = current.move(d[0], d[1]);
                    int nextDist = next.distanceTo(playerPos);
                    if (nextDist < minDist) {
                        minDist = nextDist;
                        chosen = d;
                    }
                }
            }
        } else {
            chosen = validMoves.get((int)(Math.random() * validMoves.size()));
        }

        ghost.setLastDirection(chosen);
        return current.move(chosen[0], chosen[1]);
    }
}
