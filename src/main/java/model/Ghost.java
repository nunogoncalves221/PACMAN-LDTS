package model;

import com.googlecode.lanterna.TextColor;
import model.entities.DynamicEntity;

public class Ghost extends DynamicEntity {

    private final TextColor originalColor;
    private final Position initialPosition;
    private boolean isAlive;
    private int respawnTimer = 0;
    private int[] lastDirection = null;
    public static final int score = 200;
    private static final int respawn_time = 24; // 4 seconds (fps * seconds)

    public Ghost(Position position) {
        super(position, 'G', new TextColor.RGB(255, 0, 0));
        this.originalColor = getColor();
        this.initialPosition = position;
        this.isAlive = true;
    }

    public void setPoweredColor(boolean powered) {
        if (powered) {
            setColor(new TextColor.RGB(0,0,255)); // blue
        } else {
            setColor(originalColor);
        }
    }

    public void die() {
        isAlive = false;
        respawnTimer = respawn_time;
        // move out of the map
        setPosition(new Position(-1, -1));
        lastDirection = null;
    }

    public void update() {
        if (!isAlive) {
            respawnTimer--;
            if (respawnTimer <= 0) {
                isAlive = true;
                setPosition(initialPosition);
            }
        }
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void reset() {
        isAlive = true;
        respawnTimer = 0;
        setPosition(initialPosition);
    }


    // for forward bias strategy
    public int[] getLastDirection() {
        return lastDirection;
    }

    public void setLastDirection(int[] dir) {
        lastDirection = dir;
    }
}
