    package gui;

    import com.googlecode.lanterna.graphics.TextGraphics;
    import com.googlecode.lanterna.screen.Screen;
    import com.googlecode.lanterna.input.KeyStroke;
    import com.googlecode.lanterna.TerminalSize;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;

    import static org.mockito.Mockito.*;
    import static org.junit.jupiter.api.Assertions.*;

    class LanternaGUITest {

        private Screen screen;
        private TextGraphics graphics;
        private LanternaGUI gui;

        @BeforeEach
        void setup() {
            screen = mock(Screen.class);
            graphics = mock(TextGraphics.class);
            gui = new LanternaGUI(screen, graphics);
        }

        @Test
        void testDrawText() {
            gui.drawText(0, 0, "Hello");
            verify(graphics).putString(0, 0, "Hello");
        }

        @Test
        void testDrawCharacter() {
            gui.drawCharacter(1, 1, 'X');
            verify(graphics).putString(1, 1, "X");
        }

        @Test
        void testSetColor() {
            gui.setColor(new com.googlecode.lanterna.TextColor.RGB(255, 0, 0));
            verify(graphics).setForegroundColor(any());
        }

        @Test
        void testClear() {
            gui.clear();
            verify(screen).clear();
        }

        @Test
        void testRefresh() throws Exception {
            gui.refresh();
            verify(screen).refresh();
        }

        @Test
        void testPollInput() throws Exception {
            KeyStroke key = mock(KeyStroke.class);
            when(screen.pollInput()).thenReturn(key);
            assertEquals(key, gui.pollInput());
        }

        @Test
        void testGetLastKeyPressed() throws Exception {
            KeyStroke key = mock(KeyStroke.class);
            when(screen.pollInput()).thenReturn(key);
            when(key.getCharacter()).thenReturn('a');
            assertEquals('a', gui.getLastKeyPressed());

            when(key.getCharacter()).thenReturn(null);
            assertEquals(0, gui.getLastKeyPressed());

            when(screen.pollInput()).thenReturn(null);
            assertEquals(0, gui.getLastKeyPressed());
        }

        @Test
        void testGetWidthAndHeight() {
            when(screen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));
            assertEquals(80, gui.getWidth());
            assertEquals(24, gui.getHeight());
        }

        @Test
        void testClose() throws Exception {
            gui.close();
            verify(screen).stopScreen();
        }
    }