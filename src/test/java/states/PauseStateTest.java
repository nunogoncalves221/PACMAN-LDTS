// JUnit + Mock + PiTest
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
    void testDrawDelegatesToViewer() {
        state.draw(gui);
        verify(viewer).draw();
    }

    @Test
    void testUpdateResumeSelected() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Resume");

        state.update(key);

        assertEquals(playing, state.nextState());
    }

    @Test
    void testUpdateMenuSelected() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Menu");

        state.update(key);

        assertTrue(state.nextState() instanceof MenuState);
    }

    @Test
    void testUpdateNoSelection() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.update(key)).thenReturn(false);

        state.update(key);

        assertEquals(state, state.nextState());
    }
}
