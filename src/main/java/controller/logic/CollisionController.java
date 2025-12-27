package controller.logic;

import model.PlayingModel;
import model.entities.Position;
import model.entities.StaticEntity;
import model.entities.Ghost;
import model.entities.pellets.Pellet;
import model.entities.pellets.PowerPellet;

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

    public Ghost getCollidingGhost(Position pos) {
        for (Ghost g : playingModel.getGhosts()) {
            if (g.getPosition().equals(pos)) return g;
        }
        return null;
    }

    public Pellet getCollidingPellet(Position pos) {
        for (Pellet p : playingModel.getPellets()) {
            if (p.getPosition().equals(pos)) return p;
        }
        return null;
    }

    public PowerPellet getCollidingPowerPellet(Position pos) {
        for (PowerPellet pp : playingModel.getPowerPellets()) {
            if (pp.getPosition().equals(pos)) return pp;
        }
        return null;
    }


    public boolean canMoveTo(Position pos) {
        return !isCollidingWithStatic(pos);
    }
}
