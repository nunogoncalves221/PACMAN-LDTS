package model.entities;

import com.googlecode.lanterna.TextColor;
import model.Position;

public class Ghost extends DynamicEntity {
    public Ghost(Position position) {
        super(position, 'G', new TextColor.RGB(255, 0, 0));
    }
}