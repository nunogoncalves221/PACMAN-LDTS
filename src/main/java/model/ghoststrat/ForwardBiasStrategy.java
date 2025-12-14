package model.ghoststrat;

import model.Ghost;
import model.Position;
import controller.logic.CollisionController;

import java.util.ArrayList;
import java.util.List;

public class ForwardBiasStrategy implements GhostMovementStrategy {

    private final int[][] directions = { {1,0}, {-1,0}, {0,1}, {0,-1} };
    private double keepForwardChance = 0.9; // 90% chance de continuar na mesma direção

    @Override
    public Position chooseNextPosition(Ghost ghost, CollisionController collisionController) {
        Position current = ghost.getPosition();
        int[] lastDir = ghost.getLastDirection(); // vamos precisar de guardar lastDirection no Ghost

        List<int[]> validMoves = new ArrayList<>();
        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            if (!collisionController.isCollidingWithStatic(next)) {
                validMoves.add(d);
            }
        }

        if (validMoves.isEmpty()) return current;

        // tenta continuar na mesma direção
        for (int[] d : validMoves) {
            if (lastDir != null && d[0] == lastDir[0] && d[1] == lastDir[1]) {
                if (Math.random() < keepForwardChance) {
                    ghost.setLastDirection(d);
                    return current.move(d[0], d[1]);
                }
            }
        }

        // senão escolhe random
        int[] chosen = validMoves.get((int)(Math.random() * validMoves.size()));
        ghost.setLastDirection(chosen);
        return current.move(chosen[0], chosen[1]);
    }
}
