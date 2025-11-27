package model;

import model.entities.*;
import java.util.*;

public class Model {
    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;

    public Model(int startX, int startY) {
        player = new Player(new Position(startX, startY));

        // ghosts
        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(new Position(3, 10)));
        ghosts.add(new Ghost(new Position(5, 10)));
        ghosts.add(new Ghost(new Position(7, 10)));
        ghosts.add(new Ghost(new Position(9, 10)));

        // walls
        walls = new ArrayList<>();
        for (int x = 5; x <= 15; x++) {
            walls.add(new Wall(new Position(x, 5)));
        }
        for (int y = 10; y <= 20; y++) {
            walls.add(new Wall(new Position(50, y)));
        }

    }

    public Player getPlayer() { return player; }
    public List<Ghost> getGhosts() { return ghosts; }
    public List<StaticEntity> getStaticEntities() { return walls; }
}
