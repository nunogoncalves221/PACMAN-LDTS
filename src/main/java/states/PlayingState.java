package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.PlayerController;
import gui.GUI;
import model.Model;
import viewer.PlayingViewer;

public class PlayingState implements GameState {

    private final GUI gui;
    private final Model model;
    private final PlayingViewer viewer;
    private final PlayerController playerController;

    public PlayingState(GUI gui) {
        this.gui = gui;

        this.model = new Model();
        this.viewer = new PlayingViewer(model, gui);

        this.playerController = new PlayerController(model);
    }

    @Override
    public void run() throws Exception {

        while (true) {

            gui.clear();
            viewer.draw();
            gui.refresh();

            KeyStroke key = gui.pollInput();

            if (key != null) {
                if (key.getKeyType() == KeyType.Escape)
                    break;

                playerController.update(key);
            }

            Thread.sleep(80);
        }
    }
}
