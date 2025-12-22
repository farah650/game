import java.util.ArrayList;
import java.util.List;

public class ScoreManager {

    private static ScoreManager instance;

    private int score;
    private long startTimeMillis;
    private long elapsedTimeMillis;
    private boolean timerRunning;

    private final List<ScoreObserver> observers = new ArrayList<>();

    private ScoreManager() {
        this.score = 0;
        this.elapsedTimeMillis = 0;
        this.timerRunning = false;
    }

    public static synchronized ScoreManager getInstance() {
        if (instance == null) {
            instance = new ScoreManager();
        }
        return instance;
    }

    // TIMER

    public void startTimer() {
        if (!timerRunning) {
            this.startTimeMillis = System.currentTimeMillis();
            this.timerRunning = true;
        }
    }

    public void stopTimer() {
        if (timerRunning) {
            this.elapsedTimeMillis += System.currentTimeMillis() - startTimeMillis;
            this.timerRunning = false;
        }
    }

    public void resetTimer() {
        this.elapsedTimeMillis = 0;
        this.timerRunning = false;
    }

    public long getElapsedMillis() {
        if (timerRunning) {
            return elapsedTimeMillis + (System.currentTimeMillis() - startTimeMillis);
        }
        return elapsedTimeMillis;
    }

    public long getElapsedSeconds() {
        return getElapsedMillis() / 1000;
    }

    // SCORE

    public void addScore(int points) {
        this.score += points;
        notifyObservers();
    }

    public void subtractScore(int points) {
        this.score = Math.max(0, this.score - points);
        notifyObservers();
    }

    public void resetScore() {
        this.score = 0;
        notifyObservers();
    }

    public int getScore() {
        return score;
    }

    // OBSERVER

    public void addObserver(ScoreObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(ScoreObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        long time = getElapsedMillis();
        for (ScoreObserver observer : observers) {
            observer.onScoreUpdated(score, time);
        }
    }

    public void resetGame() {
        resetScore();
        resetTimer();
    }
}
