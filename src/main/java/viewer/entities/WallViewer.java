package viewer.entities;

import gui.GUI;
import model.entities.StaticEntity;
import viewer.Viewer;

public class WallViewer extends Viewer<StaticEntity> {

    public WallViewer(StaticEntity wall, GUI gui) {
        super(wall, gui);
    }

    @Override
    public void draw() {
        gui.setColor(model.getColor());
        gui.drawCharacter(model.getPosition().getX(), model.getPosition().getY(), model.getSymbol());
    }
}
