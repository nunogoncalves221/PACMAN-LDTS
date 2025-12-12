package model.entities;

import com.googlecode.lanterna.TextColor;
import model.Position;

public abstract class Entity {
    protected Position position;
    protected char symbol;
    protected TextColor color;

    public Entity(Position position, char symbol, TextColor color) {
        this.position = position;
        this.symbol = symbol;
        this.color = color;
    }

    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }

    public char getSymbol() { return symbol; }
    public TextColor getColor() { return color; }
    public void setColor(TextColor color) { this.color = color; }
}