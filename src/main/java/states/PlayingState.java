package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.CollisionController;
import controller.PlayerController;
import gui.GUI;
import model.Model;
import viewer.PlayingViewer;

public class PlayingState implements GameState {

    private final Model model;
    private final PlayingViewer viewer;
    private final PlayerController playerController;
    private final GUI gui;

    public PlayingState(Model model, PlayingViewer viewer, GUI gui) {
        this.model = model;
        this.viewer = viewer;
        this.gui = gui;

        CollisionController collisionController = new CollisionController(model);
        this.playerController = new PlayerController(model, collisionController);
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
