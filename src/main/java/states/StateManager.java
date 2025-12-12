package states;

public class StateManager {

    private GameState current;

    public StateManager(GameState initial) {
        this.current = initial;
    }

    public GameState getCurrent() {
        return current;
    }

    public void setCurrent(GameState next) {
        this.current = next;
    }
}
