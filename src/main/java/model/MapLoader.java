package model;

import model.entities.StaticEntity;
import model.pellets.Pellet;

import java.util.List;

public class MapLoader {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;
    private List<Pellet> pellets;

    public void loadDefaultMap() {
        MapFactory mapFactory = new MapFactory();
        MapFactory.ParsedMap parsedMap = mapFactory.loadMap("levels/lvl1.txt"); // adjust path

        this.player = parsedMap.player;
        this.ghosts = parsedMap.ghosts;
        this.walls = parsedMap.walls;
        this.pellets = parsedMap.pellets;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }

    public List<StaticEntity> getWalls() {
        return walls;
    }

    public List<Pellet> getPellets() {
        return pellets;
    }
}
