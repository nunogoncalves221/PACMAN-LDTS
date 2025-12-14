package controller;

import com.googlecode.lanterna.input.KeyStroke;

public abstract class Controller {
    public abstract boolean update(KeyStroke key);
}
