package model.map;

import model.Position;
import model.Player;
import model.Wall;
import model.entities.StaticEntity;
import model.factory.GhostFactory;
import model.ghosts.Ghost;

import java.util.ArrayList;
import java.util.List;

public class MapLoader {

    public Map loadDefaultMap() {

        Player player = new Player(new Position(25, 25));

        List<Ghost> ghosts = new GhostFactory().createDefaultGhosts();

        List<StaticEntity> walls = new ArrayList<>();
        for (int x = 5; x <= 15; x++) {
            walls.add(new Wall(new Position(x, 5)));
        }

        return new Map(player, ghosts, walls);
    }
}
