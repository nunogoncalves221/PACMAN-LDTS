package model;

import model.entities.StaticEntity;
import model.pellets.Pellet;
import model.pellets.PowerPellet;

import java.util.List;

public class PlayingModel {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;
    private List<Pellet> pellets;
    private List<PowerPellet> powerPellets;

    private final Score score;

    public PlayingModel() {
        MapLoader loader = new MapLoader();
        loader.loadDefaultMap();

        this.player = loader.getPlayer();
        this.ghosts = loader.getGhosts();
        this.walls = loader.getWalls();
        this.pellets = loader.getPellets();
        this.powerPellets = loader.getPowerPellets();
        this.score = new Score();
    }

    public Player getPlayer() {
        return player;
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }

    public List<Pellet> getPellets() {
        return pellets;
    }

    public List<PowerPellet> getPowerPellets() {
        return powerPellets;
    }

    public List<StaticEntity> getStaticEntities() {
        return walls;
    }

    public Score getScore() { return score; }
}
