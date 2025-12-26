// JUnit, Pitest

package model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PauseModelTest {

    @Test
    void testGetOptions() {
        PauseModel pauseModel = new PauseModel();
        List<String> options = pauseModel.getOptions();
        assertNotNull(options);
        assertEquals(2, options.size());
        assertTrue(options.contains("Resume"));
        assertTrue(options.contains("Menu"));
    }
}
