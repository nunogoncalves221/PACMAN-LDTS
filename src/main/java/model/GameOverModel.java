package model;

import java.util.Arrays;
import java.util.List;

public class GameOverModel extends Model {

    private final List<String> options = Arrays.asList("Retry", "Menu");
    private final int score;

    public GameOverModel(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    @Override
    public List<String> getOptions() {
        return options;
    }
}
