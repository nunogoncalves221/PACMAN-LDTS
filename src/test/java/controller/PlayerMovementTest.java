package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerMovementTest {

    private KeyStroke key(KeyType type) {
        return new KeyStroke(type);
    }

    @Test
    void playerMovesUp() {
        PlayingModel playingModel = new PlayingModel();
        PlayingController controller = new PlayingController(playingModel);

        Position start = playingModel.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowUp));

        Position after = playingModel.getPlayer().getPosition();
        assertEquals(start.getX(), after.getX());
        assertEquals(start.getY() - 1, after.getY());
    }

    @Test
    void playerMovesDown() {
        PlayingModel playingModel = new PlayingModel();
        PlayingController controller = new PlayingController(playingModel);

        Position start = playingModel.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowDown));

        Position after = playingModel.getPlayer().getPosition();
        assertEquals(start.getX(), after.getX());
        assertEquals(start.getY() + 1, after.getY());
    }

    @Test
    void playerMovesLeft() {
        PlayingModel playingModel = new PlayingModel();
        PlayingController controller = new PlayingController(playingModel);

        Position start = playingModel.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowLeft));

        Position after = playingModel.getPlayer().getPosition();
        assertEquals(start.getX() - 1, after.getX());
        assertEquals(start.getY(), after.getY());
    }

    @Test
    void playerMovesRight() {
        PlayingModel playingModel = new PlayingModel();
        PlayingController controller = new PlayingController(playingModel);

        Position start = playingModel.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowRight));

        Position after = playingModel.getPlayer().getPosition();
        assertEquals(start.getX() + 1, after.getX());
        assertEquals(start.getY(), after.getY());
    }
}
