package controller.logic;

import model.PlayingModel;
import model.entities.Position;
import model.entities.StaticEntity;
import model.entities.Ghost;
import model.entities.pellets.Pellet;
import model.entities.pellets.PowerPellet;

public class CollisionController {

    private final PlayingModel playingModel;

    // initialize with the current playing model
    public CollisionController(PlayingModel playingModel) {
        this.playingModel = playingModel;
    }

    // check if a position collides with any static entity (walls)
    public boolean isCollidingWithStatic(Position pos) {
        for (StaticEntity s : playingModel.getStaticEntities()) {
            if (s.getPosition().equals(pos)) return true;
        }
        return false;
    }

    // return the ghost occupying the position, or null if none
    public Ghost getCollidingGhost(Position pos) {
        for (Ghost g : playingModel.getGhosts()) {
            if (g.getPosition().equals(pos)) return g;
        }
        return null;
    }

    // return the pellet occupying the position, or null if none
    public Pellet getCollidingPellet(Position pos) {
        for (Pellet p : playingModel.getPellets()) {
            if (p.getPosition().equals(pos)) return p;
        }
        return null;
    }

    // return the power pellet occupying the position, or null if none
    public PowerPellet getCollidingPowerPellet(Position pos) {
        for (PowerPellet pp : playingModel.getPowerPellets()) {
            if (pp.getPosition().equals(pos)) return pp;
        }
        return null;
    }

    // check if a position is free to move to (no static collision)
    public boolean canMoveTo(Position pos) {
        return !isCollidingWithStatic(pos);
    }
}
