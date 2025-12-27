// JUnit + Mock + PiTest
package states;

import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import model.PlayingModel;
import model.gameinfo.Score;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import viewer.PlayingViewer;
import controller.PlayingController;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PlayingStateTest {

    private GUI gui;
    private PlayingModel model;
    private PlayingController controller;
    private PlayingViewer viewer;
    private PlayingState state;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(PlayingModel.class);
        controller = mock(PlayingController.class);
        viewer = mock(PlayingViewer.class);

        state = new PlayingState(gui, model, controller, viewer);
    }

    @Test
    void testDrawDelegatesToViewer() {
        state.draw(gui);
        verify(gui).clear();
        verify(viewer).draw();
    }

    @Test
    void testDrawFrame() {
        state.drawFrame();
        verify(gui).clear();
        verify(viewer).draw();
    }

    @Test
    void testUpdatePauseRequested() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.isPauseRequested()).thenReturn(true);

        state.update(key);

        assertTrue(state.nextState() instanceof PauseState);
        verify(controller).clearPauseRequest();
    }

    @Test
    void testUpdateShouldExit() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.shouldExit()).thenReturn(true);
        when(model.getScore()).thenReturn(mock(Score.class));
        when(model.getScore().getValue()).thenReturn(100);

        state.update(key);

        assertTrue(state.nextState() instanceof GameOverState);
    }

    @Test
    void testUpdateNoTransition() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.isPauseRequested()).thenReturn(false);
        when(controller.shouldExit()).thenReturn(false);

        state.update(key);

        assertEquals(state, state.nextState());
    }
}
