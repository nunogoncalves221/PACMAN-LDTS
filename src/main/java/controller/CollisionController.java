package controller;

import model.Model;
import model.Position;

public class CollisionController {

    private final Model model;

    public CollisionController(Model model) {
        this.model = model;
    }

    public boolean canMoveTo(Position pos) {
        if (model.isCollidingWithStatic(pos)) return false;
        if (model.isCollidingWithGhost(pos)) return false;
        return true;
    }
}
