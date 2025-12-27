package model.gameinfo;

public class Score {
    private int value = 0;

    public int getValue() { return value; }
    public void add(int amount) { value += amount; }
}
