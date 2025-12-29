package states;

import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import model.PauseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import viewer.PauseViewer;
import controller.PauseController;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PauseStateTest {

    private GUI gui;
    private PauseModel model;
    private PauseController controller;
    private PauseViewer viewer;
    private PlayingState playing;
    private PauseState state;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(PauseModel.class);
        controller = mock(PauseController.class);
        viewer = mock(PauseViewer.class);
        playing = mock(PlayingState.class);

        state = new PauseState(gui, playing, model, controller, viewer);
    }

    @Test
    void drawDelegatesToViewer() {
        state.draw(gui);
        verify(viewer).draw();
    }

    @Test
    void updateTransitionsToPlayingStateWhenResumeSelected() {
        KeyStroke key = mock(KeyStroke.class);

        // Simulate controller update returning true (selection made)
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Resume");

        state.update(key);

        assertEquals(playing, state.nextState());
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
