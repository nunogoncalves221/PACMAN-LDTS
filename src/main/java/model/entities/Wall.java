package model.entities;

import model.Position;

public class Wall extends StaticEntity {
    public Wall(Position position) {
        super(position, '#');
    }
}
