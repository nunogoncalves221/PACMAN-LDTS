import com.googlecode.lanterna.input.KeyStroke;
import gui.GUI;
import gui.LanternaGUI;
import states.*;

public class Application {

    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUI(23, 22);

            StateManager manager = new StateManager(new MenuState(gui));

            while (manager.getCurrent() != null) {

                KeyStroke key = gui.pollInput();

                GameState state = manager.getCurrent();
                state.update(key);
                state.draw(gui);
                gui.refresh();

                GameState next = state.nextState();
                manager.setCurrent(next);

                Thread.sleep(80);
            }

            gui.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
