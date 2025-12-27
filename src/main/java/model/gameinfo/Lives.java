package model.gameinfo;

import model.entities.Player;
import model.entities.Position;

public class Lives {
    private int value = 3;
    private final Position initialPosition;

    public Lives(Position initialPosition) {
        this.initialPosition = initialPosition;
    }

    public int get() {
        return value;
    }

    public boolean lose(Player player) {
        if (value > 0) {
            value--;
            player.setPosition(initialPosition);
            return value > 0;
        }
        return false;
    }

    public void reset() {
        value = 3;
    }
}
