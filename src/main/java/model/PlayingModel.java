package model;

import model.entities.StaticEntity;
import model.pellets.Pellet;

import java.util.List;

public class PlayingModel {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;
    private List<Pellet> pellets;

    public PlayingModel() {
        MapLoader loader = new MapLoader();
        loader.loadDefaultMap();

        this.player = loader.getPlayer();
        this.ghosts = loader.getGhosts();
        this.walls = loader.getWalls();
        this.pellets = loader.getPellets();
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

    public List<StaticEntity> getStaticEntities() {
        return walls;
    }
}
