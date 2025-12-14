package viewer;

import com.googlecode.lanterna.TextColor;
import gui.GUI;
import model.MenuModel;

public class MenuViewer extends Viewer<MenuModel> {

    public MenuViewer(MenuModel model, GUI gui) {
        super(model, gui);
    }

    @Override
    public void draw() {
        int width = gui.getWidth();

        int y = 15;

        gui.setColor(new TextColor.RGB(255, 255, 255));

        String title = "PACMAN";
        gui.drawText((width - title.length()) / 2, 5, title);

        for (int i = 0; i < model.getOptions().size(); i++) {
            String option = model.getOptions().get(i);
            boolean selected = (i == model.getCurrent());

            String text = (selected ? "> " : "  ") + option;
            int x = (width - text.length()) / 2;

            gui.drawText(x, y++, text);
        }
    }
}
