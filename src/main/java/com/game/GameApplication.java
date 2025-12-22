public class GameApplication {

    public static void main(String[] args) throws InterruptedException {
        // Création du classement et abonnement au ScoreManager
        Leaderboard leaderboard = new Leaderboard();
        ScoreManager scoreManager = ScoreManager.getInstance();
        scoreManager.addObserver(leaderboard);

        // Début de partie
        scoreManager.resetGame();
        scoreManager.startTimer();

        // Simulation : le joueur gagne des points
        scoreManager.addScore(10);
        Thread.sleep(1000);
        scoreManager.addScore(20);
        Thread.sleep(1000);
        scoreManager.addScore(30);

        // Fin de partie
        scoreManager.stopTimer();

        // Sauvegarde dans le classement
        leaderboard.addScore(
                "Player1",
                scoreManager.getScore(),
                scoreManager.getElapsedMillis()
        );

        // Affichage du classement
        leaderboard.displayLeaderboard();
    }
}
