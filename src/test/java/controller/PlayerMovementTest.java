package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerMovementTest {

    private KeyStroke key(KeyType type) {
        return new KeyStroke(type);
    }

    @Test
    void playerMovesUp() {
        Model model = new Model();
        PlayingController controller = new PlayingController(model);

        Position start = model.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowUp));

        Position after = model.getPlayer().getPosition();
        assertEquals(start.getX(), after.getX());
        assertEquals(start.getY() - 1, after.getY());
    }

    @Test
    void playerMovesDown() {
        Model model = new Model();
        PlayingController controller = new PlayingController(model);

        Position start = model.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowDown));

        Position after = model.getPlayer().getPosition();
        assertEquals(start.getX(), after.getX());
        assertEquals(start.getY() + 1, after.getY());
    }

    @Test
    void playerMovesLeft() {
        Model model = new Model();
        PlayingController controller = new PlayingController(model);

        Position start = model.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowLeft));

        Position after = model.getPlayer().getPosition();
        assertEquals(start.getX() - 1, after.getX());
        assertEquals(start.getY(), after.getY());
    }

    @Test
    void playerMovesRight() {
        Model model = new Model();
        PlayingController controller = new PlayingController(model);

        Position start = model.getPlayer().getPosition();
        controller.update(key(KeyType.ArrowRight));

        Position after = model.getPlayer().getPosition();
        assertEquals(start.getX() + 1, after.getX());
        assertEquals(start.getY(), after.getY());
    }
}
