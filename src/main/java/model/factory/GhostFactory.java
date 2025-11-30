package model.factory;

import model.Position;
import model.Ghost;

import java.util.ArrayList;
import java.util.List;

public class GhostFactory {

    public List<Ghost> createDefaultGhosts() {
        List<Ghost> ghosts = new ArrayList<>();

        // spawn four ghosts
        ghosts.add(new Ghost(new Position(3, 10)));
        ghosts.add(new Ghost(new Position(5, 10)));
        ghosts.add(new Ghost(new Position(7, 10)));
        ghosts.add(new Ghost(new Position(9, 10)));

        return ghosts;
    }
}
