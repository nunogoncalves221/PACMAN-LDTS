package model;

import java.util.Arrays;
import java.util.List;

public class PauseModel extends Model {

    private final List<String> options = Arrays.asList("Resume", "Menu");

    @Override
    public List<String> getOptions() {
        return options;
    }
}
