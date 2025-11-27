package model.entities;

import model.Position;

public class Ghost extends DynamicEntity {
    public Ghost(Position position) {
        super(position, 'G');
    }
}
