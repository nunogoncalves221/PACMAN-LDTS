package controller.state;

import gui.GUI;

public interface GameState {
    boolean step(GUI gui) throws Exception;
}
