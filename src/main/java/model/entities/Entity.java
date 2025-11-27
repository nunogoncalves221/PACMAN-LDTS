package model.entities;

import model.Position;

public abstract class Entity {
    protected Position position;
    protected char symbol;

    public Entity(Position position, char symbol) {
        this.position = position;
        this.symbol = symbol;
    }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }

    public char getSymbol() { return symbol; }
}
