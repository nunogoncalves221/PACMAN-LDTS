package viewer;

import gui.GUI;
import model.PlayingModel;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class PlayingViewerTest {

    @Test
    void viewerDrawsEntitiesOnGUI() {
        GUI gui = mock(GUI.class);
        PlayingModel playingModel = new PlayingModel();

        PlayingViewer viewer = new PlayingViewer(playingModel, gui);
        viewer.draw();

        verify(gui, atLeastOnce()).setColor(any());
        verify(gui, atLeastOnce()).drawCharacter(anyInt(), anyInt(), anyChar());
    }
}
