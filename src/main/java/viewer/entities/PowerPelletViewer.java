package viewer.entities;

import gui.GUI;
import model.entities.pellets.PowerPellet;
import viewer.Viewer;

public class PowerPelletViewer extends Viewer<PowerPellet> {

    public PowerPelletViewer(PowerPellet powerpellet, GUI gui) {
        super(powerpellet, gui);
    }

    @Override
    public void draw() {
        gui.setColor(model.getColor());
        gui.drawCharacter(model.getPosition().getX(), model.getPosition().getY(), model.getSymbol());
    }
}
