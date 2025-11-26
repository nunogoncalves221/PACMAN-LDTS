package controller;
import model.Model;
import viewer.Viewer;

public class Controller {
    private Model model;
    private Viewer viewer;

    public Controller(Model m, Viewer v) {
        model = m;
        viewer = v;
    }

    public void start() {
        System.out.println("Controller started");
    }
}
