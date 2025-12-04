package model.pellets;

import com.googlecode.lanterna.TextColor;
import model.Position;
import model.entities.StaticEntity;

public class Pellet extends StaticEntity {
    public Pellet(Position position) {
        super(position, '.', new TextColor.RGB(255, 255, 0));
    }
}
