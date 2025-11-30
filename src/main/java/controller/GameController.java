package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class GameController {

    public boolean handleExit(KeyStroke key) {
        return key != null && key.getKeyType() == KeyType.Escape;
    }
}
