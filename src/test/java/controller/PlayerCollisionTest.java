package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PlayingModel;
import model.entities.Position;
import model.entities.Wall;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerCollisionTest {

    @Test
    void playerDoesNotMoveIntoWall() {
        PlayingModel playingModel = new PlayingModel();

        Position playerPos = playingModel.getPlayer().getPosition();

        //place wall avobe player
        Position wallPos = playerPos.move(0, -1);
        playingModel.getStaticEntities().add(new Wall(wallPos));

        PlayingController controller = new PlayingController(playingModel);

        // simulate upKey
        controller.update(new KeyStroke(KeyType.ArrowUp));

        assertEquals(playerPos, playingModel.getPlayer().getPosition());
    }
}
