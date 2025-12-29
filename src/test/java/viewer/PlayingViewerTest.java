package viewer;

import gui.GUI;
import model.PlayingModel;
import model.entities.Player;
import model.entities.Position;
import model.gameinfo.Score;
import model.gameinfo.Lives;
import model.entities.Ghost;
import model.entities.StaticEntity;
import model.entities.pellets.Pellet;
import model.entities.pellets.PowerPellet;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class PlayingViewerTest {

    // Creates a full model with all entities having valid positions
    private PlayingModel createFullModel() {
        PlayingModel model = Mockito.mock(PlayingModel.class);

        // Player with lives and score
        Player player = new Player(new Position(10, 10));
        when(model.getPlayer()).thenReturn(player);
        when(model.getLives()).thenReturn(new Lives());
        when(model.getScore()).thenReturn(new Score());

        // Walls with valid positions
        StaticEntity wall1 = Mockito.mock(StaticEntity.class);
        when(wall1.getPosition()).thenReturn(new Position(0, 0));
        StaticEntity wall2 = Mockito.mock(StaticEntity.class);
        when(wall2.getPosition()).thenReturn(new Position(2, 0));
        when(model.getStaticEntities()).thenReturn(List.of(wall1, wall2));

        // Pellets
        Pellet pellet = Mockito.mock(Pellet.class);
        when(pellet.getValue()).thenReturn(10);
        when(pellet.getPosition()).thenReturn(new Position(1, 2));
        when(model.getPellets()).thenReturn(new ArrayList<>(List.of(pellet)));

        // Power Pellets
        PowerPellet powerPellet = Mockito.mock(PowerPellet.class);
        when(powerPellet.getValue()).thenReturn(50);
        when(powerPellet.getPosition()).thenReturn(new Position(2, 2));
        when(model.getPowerPellets()).thenReturn(new ArrayList<>(List.of(powerPellet)));

        // Ghosts
        Ghost ghost1 = Mockito.mock(Ghost.class);
        when(ghost1.isAlive()).thenReturn(true);
        when(ghost1.getPosition()).thenReturn(new Position(5, 5));

        Ghost ghost2 = Mockito.mock(Ghost.class);
        when(ghost2.isAlive()).thenReturn(true);
        when(ghost2.getPosition()).thenReturn(new Position(6, 5));

        when(model.getGhosts()).thenReturn(new ArrayList<>(List.of(ghost1, ghost2)));

        return model;
    }

    @Test
    void drawWithFullModelDoesNotCrash() {
        PlayingModel model = createFullModel();
        GUI gui = Mockito.mock(GUI.class);

        PlayingViewer viewer = new PlayingViewer(model, gui);

        // First draw should succeed without exceptions
        viewer.draw();

        // Verify at least one text draw call occurred
        verify(gui, atLeast(1)).drawText(anyInt(), anyInt(), anyString());
    }

    @Test
    void drawMultipleTimesWithDynamicChanges() {
        PlayingModel model = createFullModel();
        GUI gui = Mockito.mock(GUI.class);

        PlayingViewer viewer = new PlayingViewer(model, gui);

        // Draw multiple times to simulate game loop
        for (int i = 0; i < 5; i++) {
            viewer.draw();
        }

        verify(gui, atLeast(5)).drawText(anyInt(), anyInt(), anyString());
    }

    @Test
    void drawWithPelletConsumed() {
        PlayingModel model = createFullModel();
        GUI gui = Mockito.mock(GUI.class);

        PlayingViewer viewer = new PlayingViewer(model, gui);

        viewer.draw(); // first draw

        // Simulate pellet being consumed
        model.getPellets().clear();

        viewer.draw(); // second draw

        verify(gui, atLeast(2)).drawText(anyInt(), anyInt(), anyString());
    }
}
