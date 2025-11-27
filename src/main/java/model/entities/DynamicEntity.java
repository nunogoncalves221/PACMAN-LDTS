package model.entities;

import model.Position;

public abstract class DynamicEntity extends Entity {
    public DynamicEntity(Position position, char symbol) {
        super(position, symbol);
    }

    public void move(int dx, int dy) {
        this.position = position.move(dx, dy);
    }
}
