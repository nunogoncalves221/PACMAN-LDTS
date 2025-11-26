package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.Model;

public class Viewer {
    private final Screen screen;

    public Viewer(Screen screen) {
        this.screen = screen;
    }

    public void draw(Model model) throws Exception {
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();



        // Draw player
        tg.putString(model.getX(), model.getY(), "O");

        screen.refresh();
    }
}