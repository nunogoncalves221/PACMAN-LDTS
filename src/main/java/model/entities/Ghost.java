package model.entities;

import com.googlecode.lanterna.TextColor;
import model.entities.ghoststrat.GhostMovementStrategy;

public class Ghost extends DynamicEntity {

    private final TextColor originalColor;
    private final Position initialPosition;
    private boolean isAlive;
    private int respawnTimer = 0;
    private int[] lastDirection = null;
    public static final int score = 200;
    private static final int respawn_time = 24;
    private GhostMovementStrategy strategy;
    private final char id;
    private GhostMovementStrategy baseStrategy;

    public Ghost(Position position, TextColor color, char id) {
        super(new Position(position.getX(), position.getY()), 'G', color);
        this.originalColor = color;
        this.initialPosition = new Position(position.getX(), position.getY());
        this.isAlive = true;
        this.id = id;
    }

    public char getId() { return id; }

    public GhostMovementStrategy getStrategy() { return strategy; }
    public void setStrategy(GhostMovementStrategy strategy) { this.strategy = strategy; }

    public void setPoweredColor(boolean powered, int powerTicksLeft) {
        if (powered) {
            if (powerTicksLeft <= 12) {
                if (powerTicksLeft % 2 == 0) setColor(new TextColor.RGB(255, 255, 255));
                else setColor(originalColor);
            } else {
                setColor(new TextColor.RGB(255, 255, 255));
            }
        } else {
            setColor(originalColor);
        }
    }

    public void die() {
        isAlive = false;
        respawnTimer = respawn_time;
        setPosition(new Position(-1, -1));
        lastDirection = null;
        strategy = null;
    }

    public void update() {
        if (!isAlive) {
            respawnTimer--;
            if (respawnTimer <= 0) {
                isAlive = true;
                setPosition(new Position(initialPosition.getX(), initialPosition.getY()));
            }
        }
    }

    public boolean isAlive() { return isAlive; }

    public void reset() {
        isAlive = true;
        respawnTimer = 0;
        setPosition(new Position(initialPosition.getX(), initialPosition.getY()));
        lastDirection = null;
        strategy = baseStrategy;
    }

    public int[] getLastDirection() { return lastDirection; }
    public void setLastDirection(int[] dir) { lastDirection = dir; }

    public void setBaseStrategy(GhostMovementStrategy s) { this.baseStrategy = s; }
    public GhostMovementStrategy getBaseStrategy() { return baseStrategy; }
}
