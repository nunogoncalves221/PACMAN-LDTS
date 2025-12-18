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

                GameState state = manager.getCurrent();

                while (accumulator >= FRAME_TIME) {

                    KeyStroke key = gui.pollInput();
                    state.update(key);

                    GameState next = state.nextState();

                    if (next == null) {
                        manager.setCurrent(null);
                        break;
                    }

                    if (next != state) {
                        manager.setCurrent(next);
                        state = next;
                    }

                    accumulator -= FRAME_TIME;
                }
                if (manager.getCurrent() == null) break;

                state.draw(gui);
                gui.refresh();

                Thread.sleep(1);
            }

            gui.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
