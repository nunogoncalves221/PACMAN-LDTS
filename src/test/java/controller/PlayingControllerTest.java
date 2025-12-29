package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.entities.Player;
import model.entities.Position;
import model.gameinfo.Score;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class PlayingControllerTest {

    private PlayingModel minimalModel() {
        PlayingModel model = Mockito.mock(PlayingModel.class);

        Player player = new Player(new Position(0, 0));

        Mockito.when(model.getPlayer()).thenReturn(player);
        Mockito.when(model.getPellets()).thenReturn(Collections.emptyList());
        Mockito.when(model.getPowerPellets()).thenReturn(Collections.emptyList());
        Mockito.when(model.getGhosts()).thenReturn(Collections.emptyList());
        Mockito.when(model.getScore()).thenReturn(new Score());

        return model;
    }

    @Test
    void escapeKeyRequestsPause() {
        PlayingModel model = minimalModel();
        PlayingController controller = new PlayingController(model);

        KeyStroke esc = new KeyStroke(KeyType.Escape);

        boolean result = controller.update(esc);

        assertTrue(controller.isPauseRequested());
        assertFalse(result);
    }

    @Test
    void clearPauseResetsPauseFlag() {
        PlayingModel model = minimalModel();
        PlayingController controller = new PlayingController(model);

        controller.update(new KeyStroke(KeyType.Escape));
        controller.clearPauseRequest();

        assertFalse(controller.isPauseRequested());
    }

    @Test
    void updateWithNullKeyDoesNotCrash() {
        PlayingModel model = minimalModel();
        PlayingController controller = new PlayingController(model);

        // defensive check: controller should handle null input safely
        assertDoesNotThrow(() -> controller.update(null));
    }
}
