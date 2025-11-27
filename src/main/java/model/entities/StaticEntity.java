package model.entities;

import model.Position;

public abstract class StaticEntity extends Entity {
    public StaticEntity(Position position, char symbol) {
        super(position, symbol);
    }
}
