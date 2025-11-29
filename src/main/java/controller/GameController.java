package controller;

import controller.state.GameState;
import controller.state.PlayingState;
import gui.GUI;
import model.Model;
import viewer.PlayingViewer;

public class GameController {

    private final GUI gui;
    private final GameState playingState;

    public GameController(Model model, PlayingViewer viewer, GUI gui) {
        this.gui = gui;
        this.playingState = new PlayingState(model, viewer);
    }

    public void run() throws Exception {
        while (playingState.step(gui)) {
        }
    }
}
