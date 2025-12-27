package model.map;

import com.googlecode.lanterna.TextColor;
import model.entities.*;
import model.entities.pellets.Pellet;
import model.entities.pellets.PowerPellet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class MapFactory {

    public ParsedMap loadMap(String resourcePath) {
        List<StaticEntity> walls = new ArrayList<>();
        List<Ghost> ghosts = new ArrayList<>();
        List<Pellet> pellets = new ArrayList<>();
        List<PowerPellet> powerPellets = new ArrayList<>();
        Player player = null;

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(getClass().getClassLoader().getResourceAsStream(resourcePath)))) {

            if (br == null) throw new RuntimeException("Could not find resource: " + resourcePath);

            String line;
            int y = 0;
            while ((line = br.readLine()) != null) {
                for (int x = 0; x < line.length(); x++) {
                    char c = line.charAt(x);
                    switch (c) {
                        case '#':
                            // wall
                            walls.add(new Wall(new Position(x, y)));
                            break;
                        case 'P':
                            // player
                            player = new Player(new Position(x, y));
                            break;
                        case 'b':
                            // blinky
                            ghosts.add(new Ghost(new Position(x, y), new TextColor.RGB(255, 0, 0), 'b'));
                            break;
                        case 'p':
                            // pinky
                            ghosts.add(new Ghost(new Position(x, y), new TextColor.RGB(255, 184, 255), 'p'));
                            break;
                        case 'i':
                            // inky
                            ghosts.add(new Ghost(new Position(x, y), new TextColor.RGB(0, 255, 255), 'i'));
                            break;
                        case 'c':
                            // clyde
                            ghosts.add(new Ghost(new Position(x, y), new TextColor.RGB(255, 184, 82), 'c'));
                            break;
                        case '.':
                            // pellet
                            pellets.add(new Pellet(new Position(x, y)));
                            break;
                        case '*':
                            // power pellet
                            powerPellets.add(new PowerPellet(new Position(x, y)));
                            break;
                    }
                }
                y++;
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load map: " + resourcePath, e);
        }

        if (player == null) throw new RuntimeException("Player not found in map: " + resourcePath);

        return new ParsedMap(player, ghosts, walls, pellets, powerPellets);
    }

    public static class ParsedMap {
        public final Player player;
        public final List<Ghost> ghosts;
        public final List<StaticEntity> walls;
        public final List<Pellet> pellets;
        public final List<PowerPellet> powerPellets;

        public ParsedMap(Player player, List<Ghost> ghosts, List<StaticEntity> walls, List<Pellet> pellets, List<PowerPellet> powerPellets) {
            this.player = player;
            this.ghosts = ghosts;
            this.walls = walls;
            this.pellets = pellets;
            this.powerPellets = powerPellets;
        }
    }
}
