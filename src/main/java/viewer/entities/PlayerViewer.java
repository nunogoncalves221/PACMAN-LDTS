package viewer.entities;

import gui.GUI;
import model.entities.Player;
import viewer.Viewer;

public class PlayerViewer extends Viewer<Player> {

    public PlayerViewer(Player player, GUI gui) {
        super(player, gui);
    }

    @Override
    public void draw() {
        gui.setColor(model.getColor());
        gui.drawCharacter(model.getPosition().getX(), model.getPosition().getY(), model.getSymbol());
    }
}
