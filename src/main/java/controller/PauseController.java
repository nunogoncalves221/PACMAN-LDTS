package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PauseModel;

public class PauseController extends Controller {

    private final PauseModel model;

    public PauseController(PauseModel model) {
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
        }

        return false;
    }
}
