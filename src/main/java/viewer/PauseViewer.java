package viewer;

import com.googlecode.lanterna.TextColor;
import gui.GUI;
import model.PauseModel;

public class PauseViewer extends Viewer<PauseModel> {

    public PauseViewer(PauseModel model, GUI gui) {
        super(model, gui);
    }

    @Override
    public void draw() {
        int width = gui.getWidth();

        gui.setColor(new TextColor.RGB(255, 255, 0));

        String title = "PAUSE";
        gui.drawText((width - title.length()) / 2, 5, title);

        int y = 12;

        for (int i = 0; i < model.getOptions().size(); i++) {
            boolean selected = (i == model.getCurrent());
            String text = (selected ? "> " : "  ") + model.getOptions().get(i);

            int x = (width - text.length()) / 2;
            gui.drawText(x, y++, text);
        }
    }
}
