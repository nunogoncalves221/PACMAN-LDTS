import controller.GameController;
import states.PlayingState;
import gui.GUI;
import gui.LanternaGUI;
import model.Model;
import viewer.PlayingViewer;

public class Application {
    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUI(50, 50);

            Model model = new Model();
            PlayingViewer viewer = new PlayingViewer(model, gui);

            PlayingState playingState = new PlayingState(model, viewer, gui);

            GameController controller = new GameController(playingState);
            controller.run();

            gui.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
