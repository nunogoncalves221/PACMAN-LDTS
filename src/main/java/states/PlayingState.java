package states;

import com.googlecode.lanterna.input.KeyStroke;
import controller.PlayingController;
import gui.GUI;
import model.PlayingModel;
import viewer.PlayingViewer;

public class PlayingState implements GameState {

    private final GUI gui;
    private final PlayingModel playingModel;
    private final PlayingViewer viewer;
    private final PlayingController playingController;

    public PlayingState(GUI gui) {
        this.gui = gui;

        this.playingModel = new PlayingModel();
        this.viewer = new PlayingViewer(playingModel, gui);

        this.playingController = new PlayingController(playingModel);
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
