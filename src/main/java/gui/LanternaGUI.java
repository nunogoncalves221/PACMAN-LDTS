package gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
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

public class LanternaGUI implements GUI {

    private final Screen screen;
    private final TextGraphics graphics;

    protected LanternaGUI(Screen screen, TextGraphics graphics) {
        this.screen = screen;
        this.graphics = graphics;
    }


    public LanternaGUI(int width, int height) throws Exception {

        // Load the square.ttf font
        URL resource = LanternaGUI.class.getClassLoader().getResource("square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        DefaultTerminalFactory factory = new DefaultTerminalFactory();

        Font loadedFont = font.deriveFont(Font.PLAIN, 40);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
        factory.setTerminalEmulatorFontConfiguration(fontConfig);
        factory.setForceAWTOverSwing(true);
        factory.setInitialTerminalSize(new TerminalSize(width, height));

        Terminal terminal = factory.createTerminal();

        ((AWTTerminalFrame) terminal).addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                e.getWindow().dispose();
            }
        });

        this.screen = new TerminalScreen(terminal);
        this.screen.setCursorPosition(null);
        this.screen.startScreen();
        this.screen.doResizeIfNecessary();

        this.graphics = screen.newTextGraphics();
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() {
        try {
            screen.refresh();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void drawText(int x, int y, String text) {
        graphics.putString(x, y, text);
    }

    @Override
    public void drawCharacter(int x, int y, char c) {
        graphics.putString(x, y, String.valueOf(c));
    }

    @Override
    public void setColor(com.googlecode.lanterna.TextColor color) {
        graphics.setForegroundColor(color);
    }

    @Override
    public char getLastKeyPressed() {
        try {
            KeyStroke key = screen.pollInput();
            if (key == null) return 0;
            if (key.getCharacter() != null)
                return key.getCharacter();
            return 0;
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void close() {
        try {
            screen.stopScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public KeyStroke pollInput() {
        try {
            return screen.pollInput();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public int getWidth() {
        return screen.getTerminalSize().getColumns();
    }

    @Override
    public int getHeight() {
        return screen.getTerminalSize().getRows();
    }


}
