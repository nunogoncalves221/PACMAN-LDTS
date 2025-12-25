// JUnit + PiTest + jqwik
package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    private Model model;

    @BeforeEach
    void setup() {
        model = new Model() {
            @Override
            public List<String> getOptions() {
                return List.of("Option1", "Option2", "Option3");
            }
        };
    }

    @Test
    void testInitialCurrent() {
        assertEquals(0, model.getCurrent());
        assertEquals("Option1", model.getSelectedOption());
    }

    @Test
    void testNextOption() {
        model.next();
        assertEquals(1, model.getCurrent());
        assertEquals("Option2", model.getSelectedOption());

        model.next();
        model.next();
        assertEquals(0, model.getCurrent());
        assertEquals("Option1", model.getSelectedOption());
    }

    @Test
    void testPreviousOption() {
        model.previous();
        assertEquals(2, model.getCurrent());
        assertEquals("Option3", model.getSelectedOption());

        model.previous();
        assertEquals(1, model.getCurrent());
        assertEquals("Option2", model.getSelectedOption());
    }

    @Property
    boolean propertyNextPreviousConsistency(@ForAll int steps) {
        int size = model.getOptions().size();
        int initial = model.getCurrent();

        int forward = ((initial + steps) % size + size) % size;
        int backward = ((initial - steps) % size + size) % size;

        for (int i = 0; i < Math.abs(steps); i++) {
            if (steps >= 0) model.next(); else model.previous();
        }

        int current = model.getCurrent();
        return current == forward || current == backward;
    }
}
