// JUnit + Mock
package controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import model.PauseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PauseControllerTest {

    private PauseController controller;
    private PauseModel model;

    @BeforeEach
    void setup() {
        model = mock(PauseModel.class);
        controller = new PauseController(model);
    }

    @Test
    void testUpdateWithNullKey() {
        assertFalse(controller.update(null));
    }

    @Test
    void testUpdateArrowUp() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowUp);

        assertFalse(controller.update(key));
        verify(model).previous();
    }

    @Test
    void testUpdateArrowDown() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowDown);

        assertFalse(controller.update(key));
        verify(model).next();
    }

    @Test
    void testUpdateEnter() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Enter);

        assertTrue(controller.update(key));
    }

    @Test
    void testUpdateDefaultKey() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Escape);

        assertFalse(controller.update(key));
        verifyNoMoreInteractions(model);
    }
}
