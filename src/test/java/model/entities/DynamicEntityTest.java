package model.entities;

import model.PositionTest;

public abstract class DynamicEntityTest extends EntityTest {
    public DynamicEntityTest(PositionTest positionTest, char symbol) {
        super(positionTest, symbol);
    }

    public void move(int dx, int dy) {
        this.positionTest = positionTest.move(dx, dy);
    }
}
