package model.entities;

import com.googlecode.lanterna.TextColor;
import model.Position;

public abstract class DynamicEntity extends Entity {
    public DynamicEntity(Position position, char symbol, TextColor color) {
        super(position, symbol, color);
    }

    public void move(int dx, int dy) {
        this.position = position.move(dx, dy);
    }
}