package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.ghosts.Ghost;
import model.Model;
import model.Player;
import model.entities.*;

public class Viewer {
    private final Screen screen;

    public Viewer(Screen screen) {
        this.screen = screen;
    }

    public void draw(Model model) throws Exception {
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        // Draw all static elements
        for (StaticEntity s : model.getStaticEntities()) {
            tg.setForegroundColor(s.getColor());
            tg.putString(
                    s.getPosition().getX(),
                    s.getPosition().getY(),
                    String.valueOf(s.getSymbol())
            );
        }

        // Draw ghosts
        for (Ghost g : model.getGhosts()) {
            tg.setForegroundColor(g.getColor());
            tg.putString(
                    g.getPosition().getX(),
                    g.getPosition().getY(),
                    String.valueOf(g.getSymbol())
            );
        }

        // Draw player
        Player p = model.getPlayer();
        tg.setForegroundColor(p.getColor());
        tg.putString(
                p.getPosition().getX(),
                p.getPosition().getY(),
                String.valueOf(p.getSymbol())
        );

        screen.refresh();
    }
}