package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import model.Model;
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

    public void gameLoop() throws Exception {
        viewer.draw(model);

        while (true) {
            KeyStroke key = screen.readInput();

            if (key == null) continue;

            if (key.getKeyType() == KeyType.EOF) break;

            switch (key.getKeyType()) {
                case ArrowUp -> model.move(0, -1);
                case ArrowDown -> model.move(0, 1);
                case ArrowLeft -> model.move(-1, 0);
                case ArrowRight -> model.move(1, 0);
                case Escape -> { return; }
            }

            viewer.draw(model);
        }
    }
}