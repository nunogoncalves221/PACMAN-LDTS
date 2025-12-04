package states;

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

    public MenuState(GUI gui) {
        this.gui = gui;

        this.model = new MenuModel();
        this.viewer = new MenuViewer(model, gui);
        this.controller = new MenuController(model);
    }

    @Override
    public void run() throws Exception {

        while (true) {

            gui.clear();
            viewer.draw();
            gui.refresh();

            KeyStroke key = gui.pollInput();

            boolean selected = controller.update(key);
            if (selected) {
                switch (model.getSelectedOption()) {
                    case "Start":
                        new PlayingState(gui).run();
                        break;

                    case "Quit":
                        return; // sai para application fechar o GUI
                }
            }

            Thread.sleep(80);
        }
    }
}
