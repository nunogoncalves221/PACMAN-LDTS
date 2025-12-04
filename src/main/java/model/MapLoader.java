package model;

import model.entities.StaticEntity;
import model.factory.GhostFactory;
import model.factory.PelletFactory;
import model.pellets.Pellet;

import java.util.ArrayList;
import java.util.List;

public class MapLoader {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;
    private List<Pellet> pellets;

    public void loadDefaultMap() {

        this.player = new Player(new Position(25, 25));

        this.ghosts = new GhostFactory().createDefaultGhosts();

        this.walls = new ArrayList<>();
        for (int x = 5; x <= 15; x++) {
            walls.add(new Wall(new Position(x, 5)));
        }

        this.pellets = new PelletFactory().creatDefaultPellets();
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

    public List<Pellet> getPellets() { return pellets;}
}
