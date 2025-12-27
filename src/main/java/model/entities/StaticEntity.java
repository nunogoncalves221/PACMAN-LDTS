package model.entities;

import com.googlecode.lanterna.TextColor;

public abstract class StaticEntity extends Entity {
    public StaticEntity(Position position, char symbol, TextColor color) {
        super(position, symbol, color);
    }
}