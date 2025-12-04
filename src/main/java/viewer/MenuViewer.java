package viewer;

import com.googlecode.lanterna.TextColor;
import gui.GUI;
import model.MenuModel;

public class MenuViewer {

    private final MenuModel model;
    private final GUI gui;

    public MenuViewer(MenuModel model, GUI gui) {
        this.model = model;
        this.gui = gui;
    }

    public void draw() {

        int y = 15;

        gui.setColor(new TextColor.RGB(255, 255, 255));
        gui.drawText(10, 5, "PACMAN");

        for (int i = 0; i < model.getOptions().size(); i++) {
            String option = model.getOptions().get(i);

            boolean selected = (i == model.getCurrent());

            String prefix = selected ? "> " : "  ";

            gui.drawText(10, y++, prefix + option);
        }
    }
}
