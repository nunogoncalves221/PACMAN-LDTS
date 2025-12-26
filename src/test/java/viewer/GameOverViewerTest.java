// JUnit + Mock + jqwik + PiTest
package viewer;

import gui.GUI;
import model.GameOverModel;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.mockito.Mockito.*;

class GameOverViewerTest {

    @Test
    void testDraw() {
        GUI gui = mock(GUI.class);
        GameOverModel model = mock(GameOverModel.class);
        when(model.getScore()).thenReturn(100);
        when(model.getOptions()).thenReturn(List.of("Restart","Exit"));
        when(model.getCurrent()).thenReturn(0);

        GameOverViewer viewer = new GameOverViewer(model, gui);
        viewer.draw();

        verify(gui, atLeast(2)).setColor(any());
        verify(gui).drawText(anyInt(), eq(5), eq("GAME OVER"));
        verify(gui).drawText(anyInt(), eq(7), eq("You scored: 100 points"));
        verify(gui).drawText(anyInt(), eq(12), eq("> Restart"));
        verify(gui).drawText(anyInt(), eq(13), eq("  Exit"));
    }

    @Property
    boolean testDrawWithAnyCurrent(@ForAll int current) {
        GUI gui = mock(GUI.class);
        GameOverModel model = mock(GameOverModel.class);
        when(model.getOptions()).thenReturn(List.of("Restart","Exit"));
        when(model.getScore()).thenReturn(100);
        int selected = Math.floorMod(current, 2);
        when(model.getCurrent()).thenReturn(selected);

        GameOverViewer viewer = new GameOverViewer(model, gui);
        viewer.draw();

        verify(gui, atLeast(2)).setColor(any());
        verify(gui, atLeast(1)).drawText(anyInt(), anyInt(), anyString());
        return true;
    }
}
