import controller.PlayerController;
import model.Model;
import viewer.Viewer;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.net.URL;

public class Application {
    public static void main(String[] args) {
        try {
            // Load the square.ttf font
            URL resource = Application.class.getClassLoader().getResource("square.ttf");
            File fontFile = new File(resource.toURI());
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);

            // Configure the terminal factory with the custom font
            DefaultTerminalFactory factory = new DefaultTerminalFactory();

            Font loadedFont = font.deriveFont(Font.PLAIN, 14);
            AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
            factory.setTerminalEmulatorFontConfiguration(fontConfig);
            factory.setForceAWTOverSwing(true);
            factory.setInitialTerminalSize(new com.googlecode.lanterna.TerminalSize(50, 50));

            // Create terminal and screen
            Terminal terminal = factory.createTerminal();

            // Add window listener to handle closing
            ((AWTTerminalFrame) terminal).addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    e.getWindow().dispose();
                }
            });

            Screen screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

            // Create viewer with the screen
            Viewer viewer = new Viewer(screen);
            Model model = new Model();
            PlayerController playerController = new PlayerController(model, viewer, screen);

            playerController.gameLoop();

            // Close the screen
            screen.stopScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}