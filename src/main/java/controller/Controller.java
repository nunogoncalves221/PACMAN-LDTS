package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import model.Model;
import model.Position;
import model.entities.Player;
import model.entities.StaticEntity;
import model.entities.Wall;
import model.entities.Ghost;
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

    private boolean canMoveTo(Position next) {
        for (StaticEntity w : model.getStaticEntities()) {
            if (w.getPosition().equals(next)) {
                System.out.println("Blocked by WALL at " + next.getX() + "," + next.getY());
                return false;
            }
        }
        return true;
    }

    private boolean checkGhostCollision(Position next) {
        for (Ghost g : model.getGhosts()) {
            if (g.getPosition().equals(next)) {
                System.out.println("GAME OVER!");
                return true;
            }
        }
        return false;
    }

    public void gameLoop() throws Exception {
        while (true) {
            viewer.draw(model);
            KeyStroke key = screen.pollInput();

            if (key != null) {
                int dx = 0, dy = 0;

                if (key.getKeyType() == KeyType.ArrowUp)    dy = -1;
                if (key.getKeyType() == KeyType.ArrowDown)  dy = 1;
                if (key.getKeyType() == KeyType.ArrowLeft)  dx = -1;
                if (key.getKeyType() == KeyType.ArrowRight) dx = 1;

                if (dx != 0 || dy != 0) {
                    Position current = model.getPlayer().getPosition();
                    Position next = current.move(dx, dy);

                    if (checkGhostCollision(next)) {
                        screen.stopScreen(); // Quit
                        return;
                    }

                    if (canMoveTo(next)) {
                        model.getPlayer().move(dx, dy);
                    }
                }

                if (key.getKeyType() == KeyType.Escape) {
                    screen.stopScreen();
                    return;
                }
            }

            Thread.sleep(80);
        }
    }
}
