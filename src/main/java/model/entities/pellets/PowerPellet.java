package model.entities.pellets;

import com.googlecode.lanterna.TextColor;
import model.entities.Position;
import model.entities.StaticEntity;

public class PowerPellet extends StaticEntity{
    private final int value = 50;
    public PowerPellet(Position position) {
        super(position, '*', new TextColor.RGB(255, 255, 0));
    }
    public int getValue() { return value; }
}
