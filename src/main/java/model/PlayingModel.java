package model;

import model.entities.StaticEntity;

import java.util.List;

public class PlayingModel {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;

    public PlayingModel() {
        MapLoader loader = new MapLoader();
        loader.loadDefaultMap();

        this.player = loader.getPlayer();
        this.ghosts = loader.getGhosts();
        this.walls = loader.getWalls();
    }

    public Player getPlayer() {
        return player;
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }

    public List<StaticEntity> getStaticEntities() {
        return walls;
    }
}
