package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.Model;
import model.Position;
import model.Wall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerCollisionTest {

    @Test
    void playerDoesNotMoveIntoWall() {
        Model model = new Model();

        Position playerPos = model.getPlayer().getPosition();

        Position wallPos = playerPos.move(0, -1);
        model.getStaticEntities().add(new Wall(wallPos));

        PlayingController controller = new PlayingController(model);

        controller.update(new KeyStroke(KeyType.ArrowUp));

        assertEquals(playerPos, model.getPlayer().getPosition());
    }
}
