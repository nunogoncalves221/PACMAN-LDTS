import controller.GameController;
import gui.GUI;
import gui.LanternaGUI;
import model.Model;
import viewer.Viewer;

public class Application {
    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUI(50, 50);

            Model model = new Model();
            Viewer viewer = new Viewer(gui);
            GameController controller = new GameController(model, viewer, gui);

            controller.gameLoop();
            gui.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
