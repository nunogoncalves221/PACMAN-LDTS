package controller.logic;

import model.PlayingModel;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;

public class CollisionController {

    private final PlayingModel playingModel;

    public CollisionController(PlayingModel playingModel) {
        this.playingModel = playingModel;
    }

    public boolean isCollidingWithStatic(Position pos) {
        for (StaticEntity s : playingModel.getStaticEntities()) {
            if (s.getPosition().equals(pos)) return true;
        }
        return false;
    }

    public boolean isCollidingWithGhost(Position pos) {
        for (Ghost g : playingModel.getGhosts()) {
            if (g.getPosition().equals(pos)) return true;
        }
        return false;
    }

    public boolean canMoveTo(Position pos) {
        return !isCollidingWithStatic(pos);
    }
}
