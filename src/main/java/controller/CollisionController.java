package controller;

import model.Model;
import model.Position;
import model.entities.StaticEntity;
import model.ghosts.Ghost;

public class CollisionController {

    private final Model model;

    public CollisionController(Model model) {
        this.model = model;
    }

    public boolean isCollidingWithStatic(Position pos) {
        for (StaticEntity s : model.getStaticEntities()) {
            if (s.getPosition().equals(pos)) return true;
        }
        return false;
    }

    public boolean isCollidingWithGhost(Position pos) {
        for (Ghost g : model.getGhosts()) {
            if (g.getPosition().equals(pos)) return true;
        }
        return false;
    }

    public boolean canMoveTo(Position pos) {
        if (isCollidingWithStatic(pos)) return false;
        if (isCollidingWithGhost(pos)) return false;
        return true;
    }
}
