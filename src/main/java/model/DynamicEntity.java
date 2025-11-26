package model;

public abstract class DynamicEntity extends Entity {

    public DynamicEntity(int x, int y, char symbol) {
        super(x, y, symbol);
    }

    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
}
