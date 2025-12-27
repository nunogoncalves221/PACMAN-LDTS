package viewer.entities;

import gui.GUI;
import model.entities.Ghost;
import viewer.Viewer;

public class GhostViewer extends Viewer<Ghost> {

    public GhostViewer(Ghost ghost, GUI gui) {
        super(ghost, gui);
    }

    @Override
    public void draw() {
        gui.setColor(model.getColor());
        gui.drawCharacter(model.getPosition().getX(), model.getPosition().getY(), model.getSymbol());
    }
}
