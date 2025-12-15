package model;

import com.googlecode.lanterna.TextColor;
import model.entities.DynamicEntity;
import model.playerstate.PlayerState;
import model.playerstate.NormalState;
import model.playerstate.PoweredState;

public class Player extends DynamicEntity {

    private PlayerState state;
    private final Position initialPosition;


    public Player(Position position) {
        super(position, 'O', new TextColor.RGB(255, 255, 0));
        this.initialPosition = position;
        this.state = new NormalState();
    }

    public void setState(PlayerState state) {
        this.state = state;
        System.out.println(state.getClass().getSimpleName());
    }

    public PlayerState getState() {
        return state;
    }

    public void update() {
        if (state instanceof PoweredState powered) {
            powered.update(this);
        }
    }

    public void reset() {
        setPosition(initialPosition);
        setState(new NormalState());
    }


    public void collideWithGhost(Ghost ghost) {
        state.handleGhostCollision(this, ghost);
    }
}
