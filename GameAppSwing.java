import javax.swing.*;
import java.awt.*;

public class GameAppSwing {

    private final GameContext game;
    private final PlayerContext player;
    private JLabel gameStateLabel;
    private JLabel playerStateLabel;
    private JFrame frame;

    public GameAppSwing() {
        game = new GameContext();
        player = new PlayerContext();
        player.setGameContext(game);
        initUI();
    }

    private void initUI() {
        frame = new JFrame("State Pattern - Swing Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));

        JPanel labelPanel = new JPanel(new GridLayout(2, 1));
        gameStateLabel = new JLabel("Game: " + game.getStateName());
        playerStateLabel = new JLabel("Player: " + player.getStateName());
        labelPanel.add(gameStateLabel);
        labelPanel.add(playerStateLabel);
        frame.add(labelPanel, BorderLayout.NORTH);

        JPanel controls = new JPanel();
        controls.setLayout(new BoxLayout(controls, BoxLayout.Y_AXIS));

        JPanel gameControls = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        String[] gButtons = {"START","PAUSE","RESUME","BACK_TO_MENU","GAME_OVER","QUIT"};
        for (String name : gButtons) {
            JButton b = new JButton(name);
            b.addActionListener(e -> { game.handleInput(name); updateLabels(); });
            gameControls.add(b);
        }

        JPanel playerControls = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        String[] pButtons = {"LEFT","RIGHT","JUMP","HIT","STOP"};
        for (String name : pButtons) {
            JButton b = new JButton(name);
            b.addActionListener(e -> { player.handleInput(name); updateLabels(); });
            playerControls.add(b);
        }

        controls.add(new JLabel("Game Controls:"));
        controls.add(gameControls);
        controls.add(Box.createVerticalStrut(6));
        controls.add(new JLabel("Player Controls:"));
        controls.add(playerControls);

        frame.add(controls, BorderLayout.CENTER);

        frame.pack();
        frame.setSize(760, 200);
        frame.setLocationRelativeTo(null);
    }

    private void updateLabels() {
        gameStateLabel.setText("Game: " + game.getStateName());
        playerStateLabel.setText("Player: " + player.getStateName());
    }

    public void show() {
        SwingUtilities.invokeLater(() -> frame.setVisible(true));
    }

    public static void main(String[] args) {
        new GameAppSwing().show();
    }
}
