package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import model.Model;
import model.entities.*;

public class Viewer {
    private final Screen screen;

    public Viewer() throws Exception {
        this.screen = new DefaultTerminalFactory()
                .setInitialTerminalSize(new com.googlecode.lanterna.TerminalSize(100, 50))
                .createScreen();

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
    }

    public Screen getScreen() {
        return screen;
    }

    public void draw(Model model) throws Exception {
        // wipe screen
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        // draw all static elements
        for (StaticEntity s : model.getStaticEntities()) {
            tg.putString(
                    s.getPosition().getX(),
                    s.getPosition().getY(),
                    String.valueOf(s.getSymbol())
            );
        }

        // draw ghosts
        for (Ghost g : model.getGhosts()) {
            tg.putString(
                    g.getPosition().getX(),
                    g.getPosition().getY(),
                    String.valueOf(g.getSymbol())
            );
        }

        // draw player
        Player p = model.getPlayer();
        tg.putString(
                p.getPosition().getX(),
                p.getPosition().getY(),
                String.valueOf(p.getSymbol())
        );

        screen.refresh();
    }

    public void close() throws Exception {
        screen.stopScreen();
    }
}