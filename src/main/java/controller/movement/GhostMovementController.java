package movement;

import model.PlayingModel;
import model.Ghost;
import model.Position;
import controller.logic.CollisionController;

import java.util.ArrayList;
import java.util.List;

public class GhostMovementController {

    private final PlayingModel playingModel;
    private final CollisionController collisionController;

    private final int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public GhostMovementController(PlayingModel model, CollisionController collisionController) {
        this.playingModel = model;
        this.collisionController = collisionController;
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
        List<int[]> validMoves = new ArrayList<>();
        Position current = ghost.getPosition();

        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            if (!collisionController.isCollidingWithStatic(next)) {
                validMoves.add(d);
            }
        }

        if (validMoves.isEmpty()) return;

        int[] chosen = validMoves.get((int)(Math.random() * validMoves.size()));
        ghost.setPosition(current.move(chosen[0], chosen[1]));
    }
}
