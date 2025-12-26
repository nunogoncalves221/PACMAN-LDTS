// JUnit + Mock + PiTest
package states;

import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import model.MenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import viewer.MenuViewer;
import controller.MenuController;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class MenuStateTest {

    private GUI gui;
    private MenuModel model;
    private MenuController controller;
    private MenuViewer viewer;
    private MenuState state;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(MenuModel.class);
        controller = mock(MenuController.class);
        viewer = mock(MenuViewer.class);

        state = new MenuState(gui, model, controller, viewer);
    }

    @Test
    void testDrawDelegatesToViewer() {
        state.draw(gui);
        verify(gui).clear();
        verify(viewer).draw();
    }

    @Test
    void testUpdateStartSelected() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Start");

        state.update(key);

        assertTrue(state.nextState() instanceof PlayingState);
    }

    @Test
    void testUpdateQuitSelected() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.update(key)).thenReturn(true);
        when(model.getSelectedOption()).thenReturn("Quit");

        state.update(key);

        assertNull(state.nextState());
    }

    @Test
    void testUpdateNoSelection() {
        KeyStroke key = mock(KeyStroke.class);
        when(controller.update(key)).thenReturn(false);

        state.update(key);

        assertEquals(state, state.nextState());
    }
}
