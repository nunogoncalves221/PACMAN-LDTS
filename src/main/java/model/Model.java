package model;

import java.util.List;

public abstract class Model {

    protected int current = 0;

    public abstract List<String> getOptions();

    public int getCurrent() {
        return current;
    }

    public void next() {
        current = (current + 1) % getOptions().size();
    }

    public void previous() {
        current = (current - 1 + getOptions().size()) % getOptions().size();
    }

    public String getSelectedOption() {
        return getOptions().get(current);
    }
}
