// JUnit + Mock + jqwik + PiTest
package viewer;

import gui.GUI;
import model.PauseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PauseViewerTest {

    private GUI gui;
    private PauseModel model;
    private PauseViewer viewer;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(PauseModel.class);
        when(model.getOptions()).thenReturn(List.of("Resume", "Exit"));
        when(model.getCurrent()).thenReturn(0);
        viewer = new PauseViewer(model, gui);
    }

    @Test
    void testDraw() {
        viewer.draw();
        verify(gui).setColor(any());
        verify(gui).drawText(anyInt(), eq(5), eq("PAUSE"));
        verify(gui).drawText(anyInt(), eq(12), eq("> Resume"));
        verify(gui).drawText(anyInt(), eq(13), eq("  Exit"));
    }

    @Property
    boolean testDrawWithAnyCurrent(@ForAll int current) {
        int size = 2;
        int selected = Math.floorMod(current, size);
        when(model.getCurrent()).thenReturn(selected);
        viewer.draw();
        return true;
    }
}
