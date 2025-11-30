package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.Position;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerControllerMockTest {

    @Test
    void pressingUpMovesPlayerUp() {
        PlayingModel playingModel = new PlayingModel();
        PlayingController controller = new PlayingController(playingModel);

        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowUp);

        Position start = playingModel.getPlayer().getPosition();
        controller.update(key);

        Position end = playingModel.getPlayer().getPosition();
        assertEquals(start.getX(), end.getX());
        assertEquals(start.getY() - 1, end.getY());
    }
}
