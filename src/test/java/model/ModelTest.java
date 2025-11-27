package model;

import model.entities.GhostTest;
import model.entities.PlayerTest;
import model.entities.StaticEntityTest;
import model.entities.WallTest;

import java.util.ArrayList;
import java.util.List;

public class ModelTest {
    private PlayerTest playerTest;
    private List<GhostTest> ghostTests;
    private List<StaticEntityTest> walls;

    public ModelTest() {
        // player
        playerTest = new PlayerTest(new PositionTest(50, 25));

        // ghosts
        ghostTests = new ArrayList<>();
        ghostTests.add(new GhostTest(new PositionTest(3, 10)));
        ghostTests.add(new GhostTest(new PositionTest(5, 10)));
        ghostTests.add(new GhostTest(new PositionTest(7, 10)));
        ghostTests.add(new GhostTest(new PositionTest(9, 10)));

        // walls
        walls = new ArrayList<>();
        for (int x = 5; x <= 15; x++) {
            walls.add(new WallTest(new PositionTest(x, 5)));
        }
        for (int y = 10; y <= 20; y++) {
            walls.add(new WallTest(new PositionTest(50, y)));
        }

    }

    public PlayerTest getPlayer() { return playerTest; }
    public List<GhostTest> getGhosts() { return ghostTests; }
    public List<StaticEntityTest> getStaticEntities() { return walls; }
}
