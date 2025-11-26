import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import controller.Controller;
import model.Model;
import viewer.Viewer;

public class Application {
    public static void main(String[] args) {
        try {
            Screen screen = new DefaultTerminalFactory()
                    .setInitialTerminalSize(new com.googlecode.lanterna.TerminalSize(100, 50))
                    .createScreen();

            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

            Model model = new Model(25, 25);  // start in the middle
            Viewer viewer = new Viewer(screen);
            Controller controller = new Controller(model, viewer, screen);

            controller.gameLoop();

            screen.stopScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}