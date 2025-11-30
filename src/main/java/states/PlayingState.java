package states;

import com.googlecode.lanterna.input.KeyStroke;
import controller.PlayingController;
import gui.GUI;
import model.Model;
import viewer.PlayingViewer;

public class PlayingState implements GameState {

    private final GUI gui;
    private final Model model;
    private final PlayingViewer viewer;
    private final PlayingController playingController;

    public PlayingState(GUI gui) {
        this.gui = gui;

        this.model = new Model();
        this.viewer = new PlayingViewer(model, gui);

        this.playingController = new PlayingController(model);
    }

    @Override
    public void run() throws Exception {

        while (true) {

            gui.clear();
            viewer.draw();
            gui.refresh();

            KeyStroke key = gui.pollInput();

            // agora o controller trata do ESCAPE
            boolean exit = playingController.update(key);
            if (exit) break;

            Thread.sleep(80);
        }
    }
}
