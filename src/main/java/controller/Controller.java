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
        if (model.isCollidingWithStatic(pos)) {
            return false;
        }

        if (model.isCollidingWithGhost(pos)) {
            return false;
        }

        return true;
    }

    public void gameLoop() throws Exception {
        while (true) {
            viewer.draw(model);

            KeyStroke key = screen.pollInput();

            if (key != null) {
                Position currentPos = model.getPlayer().getPosition();
                Position newPos = null;

                if (key.getKeyType() == KeyType.ArrowUp)
                    newPos = currentPos.move(0, -1);
                else if (key.getKeyType() == KeyType.ArrowDown)
                    newPos = currentPos.move(0, 1);
                else if (key.getKeyType() == KeyType.ArrowLeft)
                    newPos = currentPos.move(-1, 0);
                else if (key.getKeyType() == KeyType.ArrowRight)
                    newPos = currentPos.move(1, 0);

                if (newPos != null && canMoveTo(newPos)) {
                    model.getPlayer().setPosition(newPos);
                }

                if (key.getKeyType() == KeyType.Escape)
                    return;
            }

            Thread.sleep(80);
        }
    }
}