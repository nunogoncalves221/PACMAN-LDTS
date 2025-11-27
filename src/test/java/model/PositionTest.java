package model;

public class PositionTest {
    private final int x;
    private final int y;

    public PositionTest(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public PositionTest move(int dx, int dy) {
        return new PositionTest(x + dx, y + dy);
    }
}
