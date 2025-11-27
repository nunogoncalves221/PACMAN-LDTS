package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.ModelTest;
import model.entities.GhostTest;
import model.entities.PlayerTest;
import model.entities.StaticEntityTest;

public class ViewerTest {
    private final Screen screen;

    public ViewerTest(Screen screen) {
        this.screen = screen;
    }

    public void draw(ModelTest modelTest) throws Exception {
        // wipe screen
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        // draw all static elements
        for (StaticEntityTest s : modelTest.getStaticEntities()) {
            tg.putString(
                    s.getPosition().getX(),
                    s.getPosition().getY(),
                    String.valueOf(s.getSymbol())
            );
        }

        // draw ghosts
        for (GhostTest g : modelTest.getGhosts()) {
            tg.putString(
                    g.getPosition().getX(),
                    g.getPosition().getY(),
                    String.valueOf(g.getSymbol())
            );
        }

        // draw player
        PlayerTest p = modelTest.getPlayer();
        tg.putString(
                p.getPosition().getX(),
                p.getPosition().getY(),
                String.valueOf(p.getSymbol())
        );

        screen.refresh();
    }
}
