package states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StateManagerTest {

    private GameState initial;
    private GameState next;
    private StateManager manager;

    @BeforeEach
    void setup() {
        initial = new GameState() {
            @Override
            public void update(com.googlecode.lanterna.input.KeyStroke key) {}

            @Override
            public void draw(gui.GUI gui) {}

            @Override
            public GameState nextState() { return this; }
        };
        next = new GameState() {
            @Override
            public void update(com.googlecode.lanterna.input.KeyStroke key) {}

            @Override
            public void draw(gui.GUI gui) {}

            @Override
            public GameState nextState() { return this; }
        };

        manager = new StateManager(initial);
    }

    @Test
    void getCurrentReturnsInitialState() {
        // Current state should be the one passed to constructor
        assertEquals(initial, manager.getCurrent());
    }

    @Test
    void setCurrentUpdatesCurrentState() {
        // setCurrent should update the current state
        manager.setCurrent(next);
        assertEquals(next, manager.getCurrent());
    }
}
