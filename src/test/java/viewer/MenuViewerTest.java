// JUnit + Mock + jqwik + PiTest
package viewer;

import gui.GUI;
import model.MenuModel;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.mockito.Mockito.*;

class MenuViewerTest {

    @Property
    boolean testDrawWithAnyCurrent(@ForAll int current) {
        GUI gui = mock(GUI.class);
        MenuModel model = mock(MenuModel.class);
        when(model.getOptions()).thenReturn(List.of("Start","Exit"));
        int selected = Math.floorMod(current, 2);
        when(model.getCurrent()).thenReturn(selected);

        MenuViewer viewer = new MenuViewer(model, gui);
        viewer.draw();

        verify(gui, atLeast(1)).setColor(any());
        verify(gui, atLeast(1)).drawText(anyInt(), anyInt(), anyString());
        return true;
    }
}
