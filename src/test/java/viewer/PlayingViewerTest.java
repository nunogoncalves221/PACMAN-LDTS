package viewer;

import gui.GUI;
import model.Model;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class PlayingViewerTest {

    @Test
    void viewerDrawsEntitiesOnGUI() {
        GUI gui = mock(GUI.class);
        Model model = new Model();

        PlayingViewer viewer = new PlayingViewer(model, gui);
        viewer.draw();

        verify(gui, atLeastOnce()).setColor(any());
        verify(gui, atLeastOnce()).drawCharacter(anyInt(), anyInt(), anyChar());
    }
}
