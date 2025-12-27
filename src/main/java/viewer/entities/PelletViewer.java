package viewer.entities;

import gui.GUI;
import model.entities.pellets.Pellet;
import viewer.Viewer;

public class PelletViewer extends Viewer<Pellet> {

    public PelletViewer(Pellet pellet, GUI gui) {
        super(pellet, gui);
    }

    @Override
    public void draw() {
        gui.setColor(model.getColor());
        gui.drawCharacter(model.getPosition().getX(), model.getPosition().getY(), model.getSymbol());
    }

}
