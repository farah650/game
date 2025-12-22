public class RunningState implements PlayerState {

    private final PlayerContext player;

    public RunningState(PlayerContext player) {
        this.player = player;
    }

    @Override
    public void enter() {
        System.out.println("Player RUNNING");
        // lancer animation de course
    }

    @Override
    public void update() {
        // mise à jour du déplacement horizontal, etc.
    }

    @Override
    public void handleInput(String input) {
        switch (input) {
            case "STOP":
                player.setState(new IdleState(player));
                break;
            case "JUMP":
                player.setState(new JumpingState(player));
                break;
            case "HIT": // touché par un ennemi
                player.setState(new DyingState(player));
                break;
        }
    }

    @Override
    public void exit() {
        // rien de spécial
    }
}
