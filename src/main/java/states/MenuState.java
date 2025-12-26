package states;

import audio.SoundManager;
import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import model.MenuModel;
import controller.MenuController;
import viewer.MenuViewer;

public class MenuState implements GameState {

    private final GUI gui;
    private final MenuModel model;
    private final MenuViewer viewer;
    private final MenuController controller;

    private GameState next = this;

    public MenuState(GUI gui, MenuModel model, MenuController controller, MenuViewer viewer) {
        this.gui = gui;
        this.model = model;
        this.controller = controller;
        this.viewer = viewer;
        this.next = this;
        SoundManager.getInstance().playMusic("/sounds/menu.wav", true);
    }


    public MenuState(GUI gui) {
        this.gui = gui;
        this.model = new MenuModel();
        this.viewer = new MenuViewer(model, gui);
        this.controller = new MenuController(model);
        SoundManager.getInstance().playMusic("/sounds/menu.wav", true);
    }

    @Override
    public void update(KeyStroke key) {
        boolean selected = controller.update(key);
        if (selected) {
            String option = model.getSelectedOption();

            if (option.equals("Start")) {
                next = new PlayingState(gui);
            }

            if (option.equals("Quit")) {
                next = null;
            }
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
