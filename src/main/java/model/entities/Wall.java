package model.entities;

import com.googlecode.lanterna.TextColor;
import model.Position;

public class Wall extends StaticEntity {
    public Wall(Position position) {
        super(position, '#', new TextColor.RGB(0, 100, 255));
    }
}