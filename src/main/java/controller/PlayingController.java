package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;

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

        if (isCollidingWithGhost(playingModel.getPlayer().getPosition())) {
            return true; // end game
        }

        return false;
    }
}
