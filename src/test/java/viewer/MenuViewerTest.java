// JUnit + Mock + jqwik + PiTest
package viewer;

import gui.GUI;
import model.MenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.mockito.Mockito.*;

class MenuViewerTest {

    private GUI gui;
    private MenuModel model;
    private MenuViewer viewer;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(MenuModel.class);
        when(model.getOptions()).thenReturn(List.of("Start", "Settings", "Exit"));
        when(model.getCurrent()).thenReturn(0);
        viewer = new MenuViewer(model, gui);
    }

    @Test
    void testDraw() {
        viewer.draw();
        verify(gui).setColor(any());
        verify(gui).drawText(anyInt(), eq(5), eq("PACMAN"));
        verify(gui).drawText(anyInt(), eq(15), eq("> Start"));
        verify(gui).drawText(anyInt(), eq(16), eq("  Settings"));
        verify(gui).drawText(anyInt(), eq(17), eq("  Exit"));
    }

    @Property
    boolean testDrawWithAnyCurrent(@ForAll int current) {
        int size = 3;
        int selected = Math.floorMod(current, size);
        when(model.getCurrent()).thenReturn(selected);
        viewer.draw();
        return true;
    }
}
