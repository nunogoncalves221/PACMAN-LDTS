package states;

import com.googlecode.lanterna.input.KeyStroke;
import controller.GameOverController;
import gui.GUI;
import model.GameOverModel;
import viewer.GameOverViewer;

public class GameOverState implements GameState {

    private final GUI gui;
    private final GameOverModel model;
    private final GameOverViewer viewer;
    private final GameOverController controller;

    private GameState next = this;

    public GameOverState(GUI gui, GameOverModel model, GameOverController controller, GameOverViewer viewer) {
        this.gui = gui;
        this.model = model;
        this.controller = controller;
        this.viewer = viewer;
        this.next = this;
    }


    public GameOverState(GUI gui, int score) {
        this.gui = gui;
        this.model = new GameOverModel(score);
        this.viewer = new GameOverViewer(model, gui);
        this.controller = new GameOverController(model);
    }

    @Override
    public void update(KeyStroke key) {
        boolean selected = controller.update(key);

        if (selected) {
            String opt = model.getSelectedOption();

            if (opt.equals("Retry"))
                next = new PlayingState(gui);

            if (opt.equals("Menu"))
                next = new MenuState(gui);
        }
    }

    @Override
    public void draw(GUI gui) {
        gui.clear();
        viewer.draw();
    }

    @Override
    public GameState nextState() {
        return next;
    }
}
