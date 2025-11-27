package model.entities;

import model.PositionTest;

public abstract class EntityTest {
    protected PositionTest positionTest;
    protected char symbol;

    public EntityTest(PositionTest positionTest, char symbol) {
        this.positionTest = positionTest;
        this.symbol = symbol;
    }

    public PositionTest getPosition() { return positionTest; }
    public void setPosition(PositionTest positionTest) { this.positionTest = positionTest; }

    public char getSymbol() { return symbol; }
}
