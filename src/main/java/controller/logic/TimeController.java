package controller.logic;

public class TimeController {

    private long pauseStart = -1;
    private long pauseDuration = 0;

    // start pause for a given duration in milliseconds
    public void startPause(long durationMillis) {
        pauseStart = System.currentTimeMillis();
        pauseDuration = durationMillis;
    }

    // check if pause is still active
    public boolean isPaused() {
        if (pauseStart == -1) return false;
        return System.currentTimeMillis() - pauseStart < pauseDuration;
    }

    // end pause
    public void endPause() {
        pauseStart = -1;
    }
}
