package gui;

import com.googlecode.lanterna.input.KeyStroke;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LanternaGUITest {

    @Test
    void testGuiInitialization() throws Exception {
        LanternaGUI gui = new LanternaGUI(10, 10);
        assertEquals(10, gui.getWidth());
        assertEquals(10, gui.getHeight());
        gui.close();
    }

    @Test
    void testDrawMethods() throws Exception {
        LanternaGUI gui = new LanternaGUI(10, 10);
        assertDoesNotThrow(() -> gui.drawText(0, 0, "Hello"));
        assertDoesNotThrow(() -> gui.drawCharacter(1, 1, 'X'));
        assertDoesNotThrow(() -> gui.setColor(new com.googlecode.lanterna.TextColor.RGB(255, 0, 0)));
        assertDoesNotThrow(gui::clear);
        assertDoesNotThrow(gui::refresh);
        gui.close();
    }

    @Test
    void testInputMethods() throws Exception {
        LanternaGUI gui = new LanternaGUI(10, 10);
        KeyStroke key = gui.pollInput();
        char last = gui.getLastKeyPressed();
        assertTrue(last == 0 || Character.isLetterOrDigit(last));
        gui.close();
    }
}
