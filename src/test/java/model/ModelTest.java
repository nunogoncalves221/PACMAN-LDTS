// JUnit + PiTest + jqwik
package model;

import org.junit.jupiter.api.Test;
import net.jqwik.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    @Test
    void testNextPreviousSelectedOption() {
        Model model = new Model() {
            @Override
            public List<String> getOptions() {
                return List.of("Option1", "Option2", "Option3");
            }
        };

        assertEquals(0, model.getCurrent());
        assertEquals("Option1", model.getSelectedOption());

        model.next();
        assertEquals(1, model.getCurrent());
        assertEquals("Option2", model.getSelectedOption());

        model.previous();
        assertEquals(0, model.getCurrent());
        assertEquals("Option1", model.getSelectedOption());
    }

    @Property
    boolean propertyNextPreviousConsistency(@ForAll("smallSteps") int steps) {
        Model model = new Model() {
            @Override
            public List<String> getOptions() {
                return List.of("Option1", "Option2", "Option3");
            }
        };

        int size = model.getOptions().size();
        int initial = model.getCurrent();

        // Limitar steps para evitar overflow
        int stepsLimited = Math.floorMod(steps, 100);

        for (int i = 0; i < Math.abs(stepsLimited); i++) {
            if (stepsLimited >= 0) model.next();
            else model.previous();
        }

        int expected = Math.floorMod(initial + stepsLimited, size);
        return model.getCurrent() == expected;
    }

    @Provide
    Arbitrary<Integer> smallSteps() {
        return Arbitraries.integers().between(-100, 100);
    }
}
