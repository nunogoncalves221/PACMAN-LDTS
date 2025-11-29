package controller.state;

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
    private final CollisionController collisionController;

    public PlayingState(Model model, PlayingViewer viewer) {
        this.model = model;
        this.viewer = viewer;
        this.collisionController = new CollisionController(model);
        this.playerController = new PlayerController(model, collisionController);
    }

    @Override
    public boolean step(GUI gui) throws Exception {

        gui.clear();
        viewer.draw();
        gui.refresh();

        KeyStroke key = gui.pollInput();

        if (key != null) {
            if (key.getKeyType() == KeyType.Escape)
                return false;

            playerController.update(key);
        }

        Thread.sleep(80);
        return true;
    }
}
