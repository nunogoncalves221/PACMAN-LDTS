package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import model.Model;
import model.entities.*;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.net.URL;

public class Viewer {
    private final Screen screen;
    private final Terminal terminal;

    public Viewer() throws Exception {
        // Load the square.ttf font
        URL resource = getClass().getClassLoader().getResource("square.ttf");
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
        this.terminal = factory.createTerminal();

        // Add window listener to handle closing
        ((AWTTerminalFrame) terminal).addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                e.getWindow().dispose();
            }
        });

        this.screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
    }

    public Screen getScreen() {
        return screen;
    }

    public void draw(Model model) throws Exception {
        // wipe screen
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();

        // draw all static elements
        for (StaticEntity s : model.getStaticEntities()) {
            tg.putString(
                    s.getPosition().getX(),
                    s.getPosition().getY(),
                    String.valueOf(s.getSymbol())
            );
        }

        // draw ghosts
        for (Ghost g : model.getGhosts()) {
            tg.putString(
                    g.getPosition().getX(),
                    g.getPosition().getY(),
                    String.valueOf(g.getSymbol())
            );
        }

        // draw player
        Player p = model.getPlayer();
        tg.putString(
                p.getPosition().getX(),
                p.getPosition().getY(),
                String.valueOf(p.getSymbol())
        );

        screen.refresh();
    }

    public void close() throws Exception {
        screen.stopScreen();
    }
}