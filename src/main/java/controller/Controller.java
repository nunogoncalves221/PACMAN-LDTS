package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import model.entities.StaticEntity;
import model.entities.Ghost;
import model.Position;
import java.util.List;
import model.*;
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

    public boolean canMoveTo(Position pos) {
        List<StaticEntity> walls = model.getStaticEntities();
        for (StaticEntity wall : walls) {
            if (wall.getPosition().equals(pos)) {
                return false;
            }
        }

        List<Ghost> ghosts = model.getGhosts();
        for (Ghost ghost : ghosts) {
            if (ghost.getPosition().equals(pos)) {
                return false;
            }
        }

        return true;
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
                    model.getPlayer().move(-2, 0);
                if (key.getKeyType() == KeyType.ArrowRight)
                    model.getPlayer().move(2, 0);

                if (key.getKeyType() == KeyType.Escape)
                    return;
            }

            Thread.sleep(80);
        }
    }
}
