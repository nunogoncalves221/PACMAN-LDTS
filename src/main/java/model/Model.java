package model;

public class Model {
    private int x, y;

    public Model(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;

        // Stay inside bounds
        x = Math.max(0, Math.min(99, x));
        y = Math.max(0, Math.min(49, y));
    }

    public int getX() { return x; }
    public int getY() { return y; }
}