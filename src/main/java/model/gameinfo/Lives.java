package model.gameinfo;

public class Lives {
    private int value = 3;

    public int get() {
        return value;
    }

    public boolean lose() {
        if (value > 0) {
            value--;
        }
        return value > 0;
    }

    public void reset() {
        value = 3;
    }
}
