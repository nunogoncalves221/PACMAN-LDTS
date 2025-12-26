// JUnit + Mock + jqwik + PiTest
package viewer;

import gui.GUI;
import model.PauseModel;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.mockito.Mockito.*;

class PauseViewerTest {

    @Property
    boolean testDrawWithAnyCurrent(@ForAll int current) {
        GUI gui = mock(GUI.class);
        PauseModel model = mock(PauseModel.class);
        when(model.getOptions()).thenReturn(List.of("Resume","Exit"));
        int selected = Math.floorMod(current, 2);
        when(model.getCurrent()).thenReturn(selected);

        PauseViewer viewer = new PauseViewer(model, gui);
        viewer.draw();

        verify(gui, atLeast(1)).setColor(any());
        verify(gui, atLeast(1)).drawText(anyInt(), anyInt(), anyString());
        return true;
    }
}
