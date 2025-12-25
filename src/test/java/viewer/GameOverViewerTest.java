// JUnit + Mock + jqwik + PiTest
package viewer;

import gui.GUI;
import model.GameOverModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameOverViewerTest {

    private GUI gui;
    private GameOverModel model;
    private GameOverViewer viewer;

    @BeforeEach
    void setup() {
        gui = mock(GUI.class);
        model = mock(GameOverModel.class);
        when(model.getScore()).thenReturn(100);
        when(model.getOptions()).thenReturn(List.of("Restart", "Exit"));
        when(model.getCurrent()).thenReturn(0);
        viewer = new GameOverViewer(model, gui);
    }

    @Test
    void testDraw() {
        viewer.draw();
        verify(gui).setColor(any());
        verify(gui).drawText(anyInt(), eq(5), eq("GAME OVER"));
        verify(gui).drawText(anyInt(), eq(7), eq("You scored: 100 points"));
        verify(gui).drawText(anyInt(), eq(12), eq("> Restart"));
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
