import gui.GUI;
import gui.LanternaGUI;
import states.MenuState;

public class Application {
    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUI(23, 23);

            MenuState menu = new MenuState(gui);
            menu.run();

            gui.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
