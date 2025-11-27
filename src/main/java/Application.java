import controller.Controller;
import model.Model;
import viewer.Viewer;

public class Application {
    public static void main(String[] args) {
        try {
            Viewer viewer = new Viewer();  // Viewer cria o screen
            Model model = new Model();
            Controller controller = new Controller(model, viewer, viewer.getScreen());

            controller.gameLoop();

            viewer.close();  // fecha o screen
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}