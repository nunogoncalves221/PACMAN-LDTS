package states;

import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import model.GameOverModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import viewer.GameOverViewer;
import controller.GameOverController;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameOverStateTest {

    private GUI gui;
    private GameOverModel model;
    private GameOverController controller;
    private GameOverViewer viewer;
    private GameOverState state;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(GameOverModel.class);
        controller = mock(GameOverController.class);
        viewer = mock(GameOverViewer.class);

        state = new GameOverState(gui, model, controller, viewer);
    }

    @Test
    void drawDelegatesToViewer() {
        // Ensure draw calls GUI clear and viewer draw
        state.draw(gui);
        verify(gui).clear();
        verify(viewer).draw();
    }

    @Test
    void updateTransitionsToPlayingStateWhenRetrySelected() {
        KeyStroke key = mock(KeyStroke.class);

        // Simulate controller update returning true (selection made)
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Retry");

        state.update(key);

        assertTrue(state.nextState() instanceof PlayingState);
    }

    @Test
    void updateTransitionsToMenuStateWhenMenuSelected() {
        KeyStroke key = mock(KeyStroke.class);

        // Simulate controller update returning true (selection made)
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Menu");

        state.update(key);

        assertTrue(state.nextState() instanceof MenuState);
    }

    @Test
    void updateKeepsSameStateWhenNoSelection() {
        KeyStroke key = mock(KeyStroke.class);

        // No selection made
        when(controller.update(key)).thenReturn(false);

        state.update(key);

        assertEquals(state, state.nextState());
    }
}
