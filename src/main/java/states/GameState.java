package states;

import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;

public interface GameState {
    void update(KeyStroke key);
    void draw(GUI gui);
    GameState nextState();
}
