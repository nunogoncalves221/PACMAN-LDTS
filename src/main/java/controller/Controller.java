package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import model.*;
import model.entities.Ghost;
import model.entities.StaticEntity;
import viewer.Viewer;

public class Controller {
    private final Model model;
    private final Viewer viewer;
    private final Screen screen;

    public Controller(Model model, Viewer viewer, Screen screen) {
        this.model = model;
        this.viewer = viewer;
        this.screen = screen;
    }

    private void checkCollisions() {
        Position playerPos = model.getPlayer().getPosition();

        // Walls
        for (StaticEntity s : model.getStaticEntities()) {
            if (s.getPosition().equals(playerPos)) {
                System.out.println("Player touched a WALL at " +
                        playerPos.getX() + "," + playerPos.getY());
            }
        }

        // Ghosts
        for (Ghost g : model.getGhosts()) {
            if (g.getPosition().equals(playerPos)) {
                System.out.println("Player touched a GHOST at " +
                        playerPos.getX() + "," + playerPos.getY());
            }
        }
    }


    public void gameLoop() throws Exception {
        while (true) {
            viewer.draw(model);

            KeyStroke key = screen.pollInput();

            if (key != null) {
                if (key.getKeyType() == KeyType.ArrowUp)
                    model.getPlayer().move(0, -1);
                if (key.getKeyType() == KeyType.ArrowDown)
                    model.getPlayer().move(0, 1);
                if (key.getKeyType() == KeyType.ArrowLeft)
                    model.getPlayer().move(-1, 0);
                if (key.getKeyType() == KeyType.ArrowRight)
                    model.getPlayer().move(1, 0);

                checkCollisions();

                if (key.getKeyType() == KeyType.Escape)
                    return;
            }

            Thread.sleep(80);
        }
    }
}
