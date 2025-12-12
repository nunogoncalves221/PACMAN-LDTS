package viewer;

import com.googlecode.lanterna.TextColor;
import gui.GUI;
import model.GameOverModel;

public class GameOverViewer {

    private final GameOverModel model;
    private final GUI gui;

    public GameOverViewer(GameOverModel model, GUI gui) {
        this.model = model;
        this.gui = gui;
    }

    public void draw() {
        gui.setColor(new TextColor.RGB(255, 0, 0));
        gui.drawText(10, 5, "GAME OVER");

        gui.setColor(new TextColor.RGB(255, 255, 255));
        gui.drawText(10, 7, "You scored: " + model.getScore() + " points");

        int y = 12;

        for (int i = 0; i < model.getOptions().size(); i++) {
            boolean selected = (i == model.getCurrent());
            String prefix = selected ? "> " : "  ";
            gui.drawText(10, y++, prefix + model.getOptions().get(i));
        }
    }
}
