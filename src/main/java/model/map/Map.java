package model.map;

import model.Player;
import model.entities.StaticEntity;
import model.ghosts.Ghost;

import java.util.List;

public class Map {
    private final Player player;
    private final List<Ghost> ghosts;
    private final List<StaticEntity> walls;

    public Map(Player player, List<Ghost> ghosts, List<StaticEntity> walls) {
        this.player = player;
        this.ghosts = ghosts;
        this.walls = walls;
    }

    public Player getPlayer() { return player; }
    public List<Ghost> getGhosts() { return ghosts; }
    public List<StaticEntity> getWalls() { return walls; }
}
