package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.MenuModel;

public class MenuController extends Controller {

    private final MenuModel model;

    public MenuController(MenuModel model) {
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
