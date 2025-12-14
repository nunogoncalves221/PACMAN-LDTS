package model;

import java.util.Arrays;
import java.util.List;

public class MenuModel extends Model {

    private final List<String> options = Arrays.asList("Start", "Quit");

    @Override
    public List<String> getOptions() {
        return options;
    }
}
