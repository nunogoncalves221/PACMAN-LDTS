package viewer;

import gui.GUI;

public abstract class Viewer<T> {

    protected final T model;
    protected final GUI gui;

    public Viewer(T model, GUI gui) {
        this.model = model;
        this.gui = gui;
    }

    public abstract void draw();
}
