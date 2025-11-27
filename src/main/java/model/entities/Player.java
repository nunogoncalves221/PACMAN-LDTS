package model.entities;

import model.Position;

public class Player extends DynamicEntity {
    public Player(Position position) {
        super(position, 'O');
    }
}
