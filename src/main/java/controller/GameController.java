package controller;

import states.GameState;

public class GameController {

    private final GameState state;

    public GameController(GameState state) {
        this.state = state;
    }

    public void run() throws Exception {
        state.run();
    }
}
