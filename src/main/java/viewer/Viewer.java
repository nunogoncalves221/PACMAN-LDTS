package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.*;

public class Viewer {
    private final Screen screen;

    public Viewer(Screen screen) {
        this.screen = screen;
    }

    public void draw(Model model) throws Exception {
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        // Draw walls
        for (Wall w : model.getWalls())
            tg.putString(w.getX(), w.getY(), String.valueOf(w.getSymbol()));

        // Draw ghosts
        for (Ghost g : model.getGhosts())
            tg.putString(g.getX(), g.getY(), String.valueOf(g.getSymbol()));

        // Draw player
        Player p = model.getPlayer();
        tg.putString(p.getX(), p.getY(), String.valueOf(p.getSymbol()));

        screen.refresh();
    }
}
