import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard implements ScoreObserver {

    private final List<ScoreRecord> records = new ArrayList<>();
    private final String recordsFilePath = "records.txt";
    private static final int MAX_RECORDS = 10;

    public Leaderboard() {
        loadRecords();
    }

    @Override
    public void onScoreUpdated(int newScore, long elapsedTimeMillis) {
        System.out.println("Leaderboard observe : score=" + newScore +
                           " | temps=" + (elapsedTimeMillis / 1000) + "s");
    }

    public void addScore(String playerName, int score, long timeMillis) {
        ScoreRecord record = new ScoreRecord(playerName, score, timeMillis);
        records.add(record);
        Collections.sort(records);

        if (records.size() > MAX_RECORDS) {
            records.subList(MAX_RECORDS, records.size()).clear();
        }

        saveRecords();
    }

    private void loadRecords() {
        try {
            File file = new File(recordsFilePath);
            if (!file.exists()) {
                System.out.println("Aucun fichier de records, il sera créé à la première sauvegarde.");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    long time = Long.parseLong(parts[2]);
                    records.add(new ScoreRecord(name, score, time));
                }
            }
            reader.close();
            Collections.sort(records);
            System.out.println("Records chargés : " + records.size());
        } catch (IOException e) {
            System.err.println("Erreur chargement records : " + e.getMessage());
        }
    }

    private void saveRecords() {
        try (FileWriter writer = new FileWriter(recordsFilePath)) {
            for (ScoreRecord record : records) {
                writer.write(record.toFileFormat() + "\n");
            }
            writer.flush();
            System.out.println("Records sauvegardés.");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde records : " + e.getMessage());
        }
    }

    public void displayLeaderboard() {
        System.out.println("========== CLASSEMENT ==========");
        int rank = 1;
        for (ScoreRecord record : records) {
            System.out.printf("%2d. %-15s | Score: %5d | Temps: %4ds%n",
                    rank++, record.playerName, record.score, record.timeSeconds);
        }
        System.out.println("================================");
    }

    public List<ScoreRecord> getRecords() {
        return new ArrayList<>(records);
    }

    public static class ScoreRecord implements Comparable<ScoreRecord> {

        public String playerName;
        public int score;
        public long timeSeconds;

        public ScoreRecord(String playerName, int score, long timeMillis) {
            this.playerName = playerName;
            this.score = score;
            this.timeSeconds = timeMillis / 1000;
        }

        @Override
        public int compareTo(ScoreRecord other) {
            return Integer.compare(other.score, this.score);
        }

        public String toFileFormat() {
            return playerName + "|" + score + "|" + (timeSeconds * 1000);
        }
    }
}
