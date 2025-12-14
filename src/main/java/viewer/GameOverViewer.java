package viewer;

import com.googlecode.lanterna.TextColor;
import gui.GUI;
import model.GameOverModel;

public class GameOverViewer extends Viewer<GameOverModel> {

    public GameOverViewer(GameOverModel model, GUI gui) {
        super(model, gui);
    }

    @Override
    public void draw() {
        int width = gui.getWidth();

        gui.setColor(new TextColor.RGB(255, 0, 0));

        String title = "GAME OVER";
        gui.drawText((width - title.length()) / 2, 5, title);

        gui.setColor(new TextColor.RGB(255, 255, 255));

        String scoreText = "You scored: " + model.getScore() + " points";
        gui.drawText((width - scoreText.length()) / 2, 7, scoreText);

        int y = 12;

        for (int i = 0; i < model.getOptions().size(); i++) {
            boolean selected = (i == model.getCurrent());
            String text = (selected ? "> " : "  ") + model.getOptions().get(i);

            int x = (width - text.length()) / 2;
            gui.drawText(x, y++, text);
        }
    }
}
