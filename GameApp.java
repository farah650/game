import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GameApp extends Application {

    private static final Logger logger = LogManager.getLogger(GameApp.class);

    private GameContext game;
    private PlayerContext player;
    private Label gameStateLabel;
    private Label playerStateLabel;

    @Override
    public void start(Stage stage) {
        game = new GameContext();
        player = new PlayerContext();

        logger.info("Starting JavaFX GameApp");

        gameStateLabel = new Label("Game: " + game.getStateName());
        playerStateLabel = new Label("Player: " + player.getStateName());

        Button startBtn = new Button("START");
        startBtn.setOnAction(e -> { game.handleInput("START"); updateLabels(); });

        Button pauseBtn = new Button("PAUSE");
        pauseBtn.setOnAction(e -> { game.handleInput("PAUSE"); updateLabels(); });

        Button resumeBtn = new Button("RESUME");
        resumeBtn.setOnAction(e -> { game.handleInput("RESUME"); updateLabels(); });

        Button backMenuBtn = new Button("BACK_TO_MENU");
        backMenuBtn.setOnAction(e -> { game.handleInput("BACK_TO_MENU"); updateLabels(); });

        Button gameOverBtn = new Button("GAME_OVER");
        gameOverBtn.setOnAction(e -> { game.handleInput("GAME_OVER"); updateLabels(); });

        Button quitBtn = new Button("QUIT");
        quitBtn.setOnAction(e -> { game.handleInput("QUIT"); updateLabels(); });

        Button leftBtn = new Button("LEFT");
        leftBtn.setOnAction(e -> { player.handleInput("LEFT"); updateLabels(); });

        Button rightBtn = new Button("RIGHT");
        rightBtn.setOnAction(e -> { player.handleInput("RIGHT"); updateLabels(); });

        Button jumpBtn = new Button("JUMP");
        jumpBtn.setOnAction(e -> { player.handleInput("JUMP"); updateLabels(); });

        Button hitBtn = new Button("HIT");
        hitBtn.setOnAction(e -> { player.handleInput("HIT"); updateLabels(); });

        HBox gameButtons = new HBox(6, startBtn, pauseBtn, resumeBtn, backMenuBtn, gameOverBtn, quitBtn);
        HBox playerButtons = new HBox(6, leftBtn, rightBtn, jumpBtn, hitBtn);

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(gameStateLabel, playerStateLabel, new Label("Game Controls:"), gameButtons,
                new Label("Player Controls:"), playerButtons);

        Scene scene = new Scene(root, 720, 180);
        stage.setTitle("State Pattern - JavaFX Demo");
        stage.setScene(scene);
        stage.show();
    }

    private void updateLabels() {
        gameStateLabel.setText("Game: " + game.getStateName());
        playerStateLabel.setText("Player: " + player.getStateName());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
