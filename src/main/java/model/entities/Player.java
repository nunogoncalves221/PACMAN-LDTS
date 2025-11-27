package model.entities;

import com.googlecode.lanterna.TextColor;
import model.Position;

public class Player extends DynamicEntity {
    public Player(Position position) {
        super(position, 'O', new TextColor.RGB(255, 255, 0));
    }
}