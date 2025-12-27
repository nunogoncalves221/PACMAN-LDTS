package model;

import model.entities.Ghost;
import model.entities.Player;
import model.entities.StaticEntity;
import model.entities.pellets.Pellet;
import model.entities.pellets.PowerPellet;
import model.gameinfo.Lives;
import model.gameinfo.Score;
import model.map.MapLoader;

import java.util.List;

public class PlayingModel {

    private Player player;
    private List<Ghost> ghosts;
    private List<StaticEntity> walls;
    private List<Pellet> pellets;
    private List<PowerPellet> powerPellets;

    private Lives lives; // novas vidas
    private final Score score;
    private final MapLoader loader;

    public PlayingModel() {
        this.loader = new MapLoader();
        loader.loadDefaultMap();

        this.player = loader.getPlayer();
        this.ghosts = loader.getGhosts();
        this.walls = loader.getWalls();
        this.pellets = loader.getPellets();
        this.powerPellets = loader.getPowerPellets();
        this.score = new Score();
        this.lives = new Lives(player.getPosition());
    }

    public PlayingModel(MapLoader loader) {
        this.loader = loader;
        loader.loadDefaultMap();
        this.player = loader.getPlayer();
        this.ghosts = loader.getGhosts();
        this.walls = loader.getWalls();
        this.pellets = loader.getPellets();
        this.powerPellets = loader.getPowerPellets();
        this.score = new Score();
        this.lives = new Lives(player.getPosition());
    }

    public PlayingModel(MapLoader loader, boolean loadMap) {
        this.loader = loader;
        if (loadMap) {
            loader.loadDefaultMap();
        }
        this.player = loader.getPlayer();
        this.ghosts = loader.getGhosts();
        this.walls = loader.getWalls();
        this.pellets = loader.getPellets();
        this.powerPellets = loader.getPowerPellets();
        this.score = new Score();
        this.lives = new Lives(player.getPosition());
    }



    public void resetLevel() {
        loader.loadDefaultMap();
        this.pellets = loader.getPellets();
        this.powerPellets = loader.getPowerPellets();
        this.player.reset();
        for (Ghost g : ghosts) {
            g.reset();
        }
        // score does not reset
    }

    public Player getPlayer() {
        return player;
    }

    public List<Ghost> getGhosts() {
        return ghosts;
    }

    public List<Pellet> getPellets() {
        return pellets;
    }

    public List<PowerPellet> getPowerPellets() {
        return powerPellets;
    }

    public List<StaticEntity> getStaticEntities() {
        return walls;
    }

    public Score getScore() {
        return score;
    }

    // getter e setter para lives
    public Lives getLives() {
        return lives;
    }

    public void setLives(Lives lives) {
        this.lives = lives;
    }
}
