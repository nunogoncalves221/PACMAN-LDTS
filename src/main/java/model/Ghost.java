package model;

import com.googlecode.lanterna.TextColor;
import model.entities.DynamicEntity;

public class Ghost extends DynamicEntity {

    private final TextColor originalColor;

    public Ghost(Position position) {
        super(position, 'G', new TextColor.RGB(255, 0, 0));
        this.originalColor = getColor();
    }

    public void setPoweredColor(boolean powered) {
        if (powered) {
            setColor(new TextColor.RGB(0,0,255)); // blue
        } else {
            setColor(originalColor);
        }
    }

}
