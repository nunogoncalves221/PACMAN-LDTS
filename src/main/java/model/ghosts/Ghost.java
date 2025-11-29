package model.ghosts;

import com.googlecode.lanterna.TextColor;
import model.Position;
import model.entities.DynamicEntity;

public class Ghost extends DynamicEntity {
    public Ghost(Position position) {
        super(position, 'G', new TextColor.RGB(255, 0, 0));
    }
}