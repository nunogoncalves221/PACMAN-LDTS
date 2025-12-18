package controller.logic;

public class TimeController {

    private long pauseStart = -1;
    private long pauseDuration = 0;

    public void startPause(long durationMillis) {
        pauseStart = System.currentTimeMillis();
        pauseDuration = durationMillis;
    }

    public boolean isPaused() {
        if (pauseStart == -1) return false;
        if (System.currentTimeMillis() - pauseStart >= pauseDuration) {
            pauseStart = -1;
            return false;
        }
        return true;
    }

    public void endPause() {
        pauseStart = -1;
    }
}
