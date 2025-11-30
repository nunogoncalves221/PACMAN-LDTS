package model;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    void playerStartsAtCorrectPosition() {
        Player player = new Player(new Position(10, 10));
        assertEquals(10, player.getPosition().getX());
        assertEquals(10, player.getPosition().getY());
    }

    @Test
    void playerHasCorrectSymbol() {
        Player player = new Player(new Position(5, 5));
        assertEquals('O', player.getSymbol());
    }

    @Test
    void playerHasCorrectColor() {
        Player player = new Player(new Position(5, 5));
        TextColor color = player.getColor();
        assertEquals(255, color.getRed());
        assertEquals(255, color.getGreen());
        assertEquals(0, color.getBlue());
    }
}
