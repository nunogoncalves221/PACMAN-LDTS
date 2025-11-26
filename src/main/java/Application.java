import controller.Controller;
import model.Model;
import viewer.Viewer;

public class Application {
    public static void main(String[] args) {
        Model model = new Model();
        Viewer viewer = new Viewer();
        Controller controller = new Controller(model, viewer);
        controller.start();
    }
}
