package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.GameOverModel;

public class GameOverController extends Controller {

    private final GameOverModel model;

    public GameOverController(GameOverModel model) {
        this.model = model;
    }

    @Override
    public boolean update(KeyStroke key) {

        if (key == null) return false;

        switch (key.getKeyType()) {
            case ArrowUp:
                model.previous();
                break;

            case ArrowDown:
                model.next();
                break;

            case Enter:
                return true;

            default:
                break;
        }

        return false;
    }
}
