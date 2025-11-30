package model;

import model.entities.StaticEntity;
import model.map.MapLoader;

import java.util.List;

public class Model {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;

    public Model() {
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
