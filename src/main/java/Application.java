import gui.GUI;
import gui.LanternaGUI;
import states.PlayingState;

public class Application {
    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUI(23, 22);

            PlayingState state = new PlayingState(gui);
            state.run();

            gui.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
