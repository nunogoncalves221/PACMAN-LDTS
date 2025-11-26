package model;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private Player player;
    private List<Ghost> ghosts;
    private List<Wall> walls;

    public Model(int startX, int startY) {
        player = new Player(startX, startY);

        // Create ghosts
        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(10, 10));
        ghosts.add(new Ghost(80, 10));
        ghosts.add(new Ghost(10, 40));
        ghosts.add(new Ghost(80, 40));

        // Random walls
        walls = new ArrayList<>();
        for (int x = 20; x < 40; x++)
            walls.add(new Wall(x, 20));

        for (int y = 5; y < 20; y++)
            walls.add(new Wall(60, y));
    }

    public Player getPlayer() { return player; }
    public List<Ghost> getGhosts() { return ghosts; }
    public List<Wall> getWalls() { return walls; }
}
