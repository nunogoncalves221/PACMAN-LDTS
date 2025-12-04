package model.factory;

import model.Position;
import model.Wall;

import java.util.ArrayList;
import java.util.List;

public class WallFactory {

    public List<Wall> createDefaultWalls() {
        List<Wall> walls = new ArrayList<>();

        // spawn walls ghosts
        walls.add(new Wall(new Position(3, 14)));
        walls.add(new Wall(new Position(5, 14)));
        walls.add(new Wall(new Position(7, 14)));
        walls.add(new Wall(new Position(9, 14)));

        return walls;
    }
}
