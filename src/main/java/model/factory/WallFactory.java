package model.factory;

import model.Position;
import model.Wall;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class WallFactory {

    public List<Wall> loadWalls(String resourcePath) {
        List<Wall> walls = new ArrayList<>();

        // Load file from resources
        InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (is == null) {
            throw new RuntimeException("Could not find resource: " + resourcePath);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            int y = 0;
            while ((line = br.readLine()) != null) {
                for (int x = 0; x < line.length(); x++) {
                    if (line.charAt(x) == '#') {
                        walls.add(new Wall(new Position(x, y)));
                    }
                }
                y++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return walls;
    }
}
