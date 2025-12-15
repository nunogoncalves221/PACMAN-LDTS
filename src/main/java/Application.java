import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import gui.LanternaGUI;
import states.*;

public class Application {

    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUI(23, 23);

            StateManager manager = new StateManager(new MenuState(gui));

            final int FPS = 6;
            final long FRAME_TIME = 1000 / FPS;

            long lastTime = System.currentTimeMillis();
            long accumulator = 0;

            while (manager.getCurrent() != null) {

                long now = System.currentTimeMillis();
                long delta = now - lastTime;
                lastTime = now;

                accumulator += delta;

                while (accumulator >= FRAME_TIME) {
                    KeyStroke key = gui.pollInput();

                    GameState state = manager.getCurrent();
                    state.update(key);

                    accumulator -= FRAME_TIME;
                }

                GameState state = manager.getCurrent();
                state.draw(gui);
                gui.refresh();

                GameState next = state.nextState();
                manager.setCurrent(next);

                Thread.sleep(1);
            }

            gui.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
