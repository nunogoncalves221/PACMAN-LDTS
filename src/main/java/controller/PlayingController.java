package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;

public class PlayingController extends GameController {

    private final PlayingModel playingModel;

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
        if (isCollidingWithStatic(pos)) return false;
        if (isCollidingWithGhost(pos)) return false;
        return true;
    }

    public boolean update(KeyStroke key) {

        // Global exit handling (provided by GameController)
        if (handleExit(key)) return true;

        if (key == null) return false;

        Position currentPos = playingModel.getPlayer().getPosition();
        Position newPos = null;

        if (key.getKeyType() == KeyType.ArrowUp)
            newPos = currentPos.move(0, -1);
        else if (key.getKeyType() == KeyType.ArrowDown)
            newPos = currentPos.move(0, 1);
        else if (key.getKeyType() == KeyType.ArrowLeft)
            newPos = currentPos.move(-1, 0);
        else if (key.getKeyType() == KeyType.ArrowRight)
            newPos = currentPos.move(1, 0);

        if (newPos != null && canMoveTo(newPos)) {
            playingModel.getPlayer().setPosition(newPos);
        }

        return false;
    }
}
