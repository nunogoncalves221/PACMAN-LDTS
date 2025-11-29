package viewer;

import gui.GUI;
import model.Model;
import model.Player;
import model.entities.StaticEntity;
import model.ghosts.Ghost;

public class Viewer {

    private final GUI gui;

    public Viewer(GUI gui) {
        this.gui = gui;
    }

    public void draw(Model model) {

        // static entities (walls, pellets, power pellets)
        for (StaticEntity s : model.getStaticEntities()) {
            gui.setColor(s.getColor());
            gui.drawCharacter(
                    s.getPosition().getX(),
                    s.getPosition().getY(),
                    s.getSymbol()
            );
        }

        // ghosts
        for (Ghost g : model.getGhosts()) {
            gui.setColor(g.getColor());
            gui.drawCharacter(
                    g.getPosition().getX(),
                    g.getPosition().getY(),
                    g.getSymbol()
            );
        }

        // player
        Player p = model.getPlayer();
        gui.setColor(p.getColor());
        gui.drawCharacter(
                p.getPosition().getX(),
                p.getPosition().getY(),
                p.getSymbol()
        );
    }
}
