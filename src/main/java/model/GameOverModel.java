package model;

import java.util.Arrays;
import java.util.List;

public class GameOverModel {

    private final List<String> options = Arrays.asList("Retry", "Quit to Menu");
    private int current = 0;
    private final int score;

    public GameOverModel(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCurrent() {
        return current;
    }

    public void next() {
        current = (current + 1) % options.size();
    }

    public void previous() {
        current = (current - 1 + options.size()) % options.size();
    }

    public String getSelectedOption() {
        return options.get(current);
    }
}
