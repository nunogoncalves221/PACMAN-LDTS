package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import model.Position;
import model.entities.StaticEntity;
import model.Ghost;

public class PlayerController extends GameController {

    private final Model model;

    public PlayerController(Model model) {
        this.model = model;
    }

    private boolean isCollidingWithStatic(Position pos) {
        for (StaticEntity s : model.getStaticEntities()) {
            if (s.getPosition().equals(pos)) return true;
        }
        return false;
    }

    private boolean isCollidingWithGhost(Position pos) {
        for (Ghost g : model.getGhosts()) {
            if (g.getPosition().equals(pos)) return true;
        }
        return false;
    }

    private boolean canMoveTo(Position pos) {
        if (isCollidingWithStatic(pos)) return false;
        if (isCollidingWithGhost(pos)) return false;
        return true;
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

        if (newPos != null && canMoveTo(newPos)) {
            model.getPlayer().setPosition(newPos);
        }
    }
}
