package states;

import com.googlecode.lanterna.input.KeyStroke;
import controller.PauseController;
import gui.GUI;
import model.PauseModel;
import viewer.PauseViewer;

public class PauseState implements GameState {

    private final GUI gui;
    private final PlayingState playing;
    private final PauseModel model;
    private final PauseViewer viewer;
    private final PauseController controller;

    private GameState next = this;

    public PauseState(GUI gui, PlayingState playing) {
        this.gui = gui;
        this.playing = playing;
        this.model = new PauseModel();
        this.viewer = new PauseViewer(model, gui);
        this.controller = new PauseController(model);
    }

    public PauseState(GUI gui, PlayingState playing, PauseModel model, PauseController controller, PauseViewer viewer) {
        this.gui = gui;
        this.playing = playing;
        this.model = model;
        this.controller = controller;
        this.viewer = viewer;
        this.next = this;
    }


    @Override
    public void update(KeyStroke key) {
        boolean selected = controller.update(key);
        if (selected) {
            String opt = model.getSelectedOption();

            if (opt.equals("Resume"))
                next = playing;

            if (opt.equals("Menu"))
                next = new MenuState(gui);
        }
    }

    @Override
    public void draw(GUI gui) {
        viewer.draw();         // desenha o menu pausa por cima
    }

    @Override
    public GameState nextState() {
        return next;
    }
}
