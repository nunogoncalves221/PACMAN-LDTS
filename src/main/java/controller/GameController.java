package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import gui.GUI;
import model.Model;
import model.Position;
import viewer.Viewer;

public class GameController {

    private final Model model;
    private final Viewer viewer;
    private final GUI gui;
    private final CollisionController collisionController;

    public GameController(Model model, Viewer viewer, GUI gui) {
        this.model = model;
        this.viewer = viewer;
        this.gui = gui;
        this.collisionController = new CollisionController(model);
    }

    public void gameLoop() throws Exception {
        while (true) {

            gui.clear();
            viewer.draw(model);
            gui.refresh();

            KeyStroke key = gui.pollInput();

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
                else if (key.getKeyType() == KeyType.Escape)
                    return;

                if (newPos != null && collisionController.canMoveTo(newPos)) {
                    model.getPlayer().setPosition(newPos);
                }
            }

            Thread.sleep(80);
        }
    }
}
