/**
 * Interface Observer pour la mise à jour du score et du temps.
 */
public interface ScoreObserver {
    void onScoreUpdated(int newScore, long elapsedTimeMillis);
}
