package controller.logic;

import com.googlecode.lanterna.input.KeyStroke;

public class InputController {

    // desired direction from last key press
    private int nextDx = 0;
    private int nextDy = 0;

    // update the desired direction based on the key pressed
    public void handleInput(KeyStroke key) {
        if (key == null) return;

        switch (key.getKeyType()) {
            case ArrowUp -> { nextDx = 0; nextDy = -1; }
            case ArrowDown -> { nextDx = 0; nextDy = 1; }
            case ArrowLeft -> { nextDx = -1; nextDy = 0; }
            case ArrowRight -> { nextDx = 1; nextDy = 0; }
            default -> {} // ignore other keys
        }
    }

    public int getNextDx() { return nextDx; }

    public int getNextDy() {
        return nextDy;
    }
}
