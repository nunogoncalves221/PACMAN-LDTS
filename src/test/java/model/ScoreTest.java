package model;

import model.gameinfo.Score;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ScoreTest {

    @Test
    void scoreStartsAtZero() {
        Score score = new Score();
        assertEquals(0, score.getValue());
    }

    @Test
    void addPointsIncreasesScore() {
        Score score = new Score();
        score.add(10);
        assertEquals(10, score.getValue());
    }

    @Test
    void multipleAddsAccumulate() {
        Score score = new Score();
        score.add(5);
        score.add(15);
        assertEquals(20, score.getValue());
    }
}
