package model;

import model.factory.GhostFactory;
import model.factory.WallFactory;

import java.util.List;

public class MapLoader {

    private Player player;
    private List<Ghost> ghosts;
    private List<Wall> walls;

    public void loadDefaultMap() {

        this.player = new Player(new Position(25, 25));

        this.ghosts = new GhostFactory().createDefaultGhosts();

        WallFactory wallFactory = new WallFactory();
        this.walls = new WallFactory().loadWalls("levels/lvl1.txt");
    }

    public Player getPlayer() {
        return player;
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }

    public List<Wall> getWalls() {
        return walls;
    }
}
