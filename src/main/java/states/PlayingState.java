package states;

import audio.SoundManager;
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

    private GameState next = this;

    public PlayingState(GUI gui) {
        this.gui = gui;
        this.playingModel = new PlayingModel();
        this.viewer = new PlayingViewer(playingModel, gui);
        this.playingController = new PlayingController(playingModel);
        SoundManager.getInstance().playMusic("/sounds/game.wav", true);
    }

    public PlayingState(GUI gui, PlayingModel playingModel, PlayingController playingController, PlayingViewer viewer) {
        this.gui = gui;
        this.playingModel = playingModel;
        this.playingController = playingController;
        this.viewer = viewer;
        this.next = this;
        SoundManager.getInstance().playMusic("/sounds/game.wav", true);
    }


    @Override
    public void update(KeyStroke key) {
        next = this;

        playingController.update(key);

        if (playingController.isPauseRequested()) {
            playingController.clearPauseRequest();
            next = new PauseState(gui, this);
        }

        if (playingController.shouldExit()) {
            int score = playingModel.getScore().getValue();
            next = new GameOverState(gui, score);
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

    public void drawFrame() {
        gui.clear();
        viewer.draw();
    }
}
