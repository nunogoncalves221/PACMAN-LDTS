package model.entities;

import com.googlecode.lanterna.TextColor;
import model.Position;

public abstract class StaticEntity extends Entity {
    public StaticEntity(Position position, char symbol, TextColor color) {
        super(position, symbol, color);
    }
}