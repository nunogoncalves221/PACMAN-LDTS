package model;

import com.googlecode.lanterna.TextColor;
import model.entities.DynamicEntity;

public class Ghost extends DynamicEntity {
    public Ghost(Position position) {
        super(position, 'G', new TextColor.RGB(255, 0, 0));
    }
}