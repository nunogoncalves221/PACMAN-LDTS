package model;

import model.entities.StaticEntity;
import model.ghosts.Ghost;
import model.map.Map;
import model.map.MapLoader;

import java.util.List;

public class Model {
    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;

    public Model() {
        Map map = new MapLoader().loadDefaultMap();
        this.player = map.getPlayer();
        this.ghosts = map.getGhosts();
        this.walls = map.getWalls();
    }

    public Player getPlayer() { return player; }
    public List<Ghost> getGhosts() { return ghosts; }
    public List<StaticEntity> getStaticEntities() { return walls; }
}
