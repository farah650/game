public class IdleState implements PlayerState {

    private final PlayerContext player;

    public IdleState(PlayerContext player) {
        this.player = player;
    }

    @Override
    public void enter() {
        // léger log d'entrée en état
        System.out.println("Player en IDLE");
        // animation Idle
    }

    @Override
    public void update() {
        // rien de spécial en idle
    }

    @Override
    public void handleInput(String input) {
        switch (input) {
            case "LEFT":
            case "RIGHT":
                player.setState(new RunningState(player));
                break;
            case "JUMP":
                player.setState(new JumpingState(player));
                break;
        }
    }

    @Override
    public void exit() {
        // nettoyage si besoin
    }
}
