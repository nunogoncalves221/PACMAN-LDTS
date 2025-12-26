// JUnit, Pitest

package model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuModelTest {

    @Test
    void testGetOptions() {
        MenuModel menuModel = new MenuModel();
        List<String> options = menuModel.getOptions();
        assertNotNull(options);
        assertEquals(2, options.size());
        assertTrue(options.contains("Start"));
        assertTrue(options.contains("Quit"));
    }
}
