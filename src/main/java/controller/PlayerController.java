package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import model.Position;

public class PlayerController {

    private final Model model;
    private final CollisionController collisionController;

    public PlayerController(Model model, CollisionController collisionController) {
        this.model = model;
        this.collisionController = collisionController;
    }

    public void update(KeyStroke key) {
        if (key == null) return;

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

        if (newPos != null && collisionController.canMoveTo(newPos)) {
            model.getPlayer().setPosition(newPos);
        }
    }
}
