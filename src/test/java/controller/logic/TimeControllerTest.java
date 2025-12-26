// JUnit + PiTest + Mock
package controller.logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TimeControllerTest {

    @Test
    void testStartAndIsPaused() throws InterruptedException {
        TimeController tc = new TimeController();
        assertFalse(tc.isPaused());

        tc.startPause(50); // 50ms
        assertTrue(tc.isPaused());

        Thread.sleep(60); // espera mais que duration
        assertFalse(tc.isPaused());
    }

    @Test
    void testEndPause() {
        TimeController tc = new TimeController();
        tc.startPause(1000);
        assertTrue(tc.isPaused());
        tc.endPause();
        assertFalse(tc.isPaused());
    }

    @Test
    void testMultiplePauses() throws InterruptedException {
        TimeController tc = new TimeController();
        tc.startPause(20);
        assertTrue(tc.isPaused());

        Thread.sleep(25);
        assertFalse(tc.isPaused());

        tc.startPause(30);
        assertTrue(tc.isPaused());

        Thread.sleep(35);
        assertFalse(tc.isPaused());
    }
}
