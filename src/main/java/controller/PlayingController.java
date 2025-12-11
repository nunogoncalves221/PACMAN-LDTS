package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;

import java.util.ArrayList;
import java.util.List;

public class PlayingController extends GameController {

    private final PlayingModel playingModel;

    // current moving direction
    private int dx = 0;
    private int dy = 0;

    // desired direction from last key press
    private int nextDx = 0;
    private int nextDy = 0;

    public PlayingController(PlayingModel playingModel) {
        this.playingModel = playingModel;
    }

    private boolean isCollidingWithStatic(Position pos) {
        for (StaticEntity s : playingModel.getStaticEntities()) {
            if (s.getPosition().equals(pos)) return true;
        }
        return false;
    }

    private boolean isCollidingWithGhost(Position pos) {
        for (Ghost g : playingModel.getGhosts()) {
            if (g.getPosition().equals(pos)) return true;
        }
        return false;
    }

    private boolean canMoveTo(Position pos) {
        return !isCollidingWithStatic(pos);
    }

    private final int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1} // possible directions ghost can go
    };

    private void moveGhost(Ghost ghost) {
        List<int[]> validMoves = new ArrayList<>();

        Position current = ghost.getPosition();

        for (int[] d : directions) {
            Position next = current.move(d[0], d[1]);
            // check if move is possible
            if (!isCollidingWithStatic(next)) {
                validMoves.add(d);
            }
        }

        if (validMoves.isEmpty()) return;

        // choose possible move at random (for now)
        int[] chosen = validMoves.get((int) (Math.random() * validMoves.size()));

        ghost.setPosition(current.move(chosen[0], chosen[1]));
    }

    public boolean update(KeyStroke key) {
        // exit handling
        if (handleExit(key)) return true;

        // update desired direction
        if (key != null) {
            switch (key.getKeyType()) {
                case ArrowUp -> { nextDx = 0; nextDy = -1; }
                case ArrowDown -> { nextDx = 0; nextDy = 1; }
                case ArrowLeft -> { nextDx = -1; nextDy = 0; }
                case ArrowRight -> { nextDx = 1; nextDy = 0; }
                default -> { }
            }
        }

        Position currentPos = playingModel.getPlayer().getPosition();

        // change direction if possible
        Position nextPos = currentPos.move(nextDx, nextDy);
        if (canMoveTo(nextPos)) {
            dx = nextDx;
            dy = nextDy;
        }

        // move in current direction if possible
        Position newPos = currentPos.move(dx, dy);
        if (canMoveTo(newPos)) {
            playingModel.getPlayer().setPosition(newPos);
        } else {
            // stop if hitting a wall
            dx = 0;
            dy = 0;
        }

        for (Ghost g : playingModel.getGhosts()) {
            moveGhost(g);
        }

        if (isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
            return true; // end game
        }

        return false;
    }
}
