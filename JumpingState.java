public class JumpingState implements PlayerState {

    private final PlayerContext player;

    public JumpingState(PlayerContext player) {
        this.player = player;
    }

    @Override
    public void enter() {
        System.out.println("Player JUMPING");
        // appliquer l'impulsion de saut et l'animation
    }

    @Override
    public void update() {
        // gérer la physique du saut, gravité, atterrissage
        // si atterrissage : retourner en Idle ou Running selon ta logique
    }

    @Override
    public void handleInput(String input) {
        if ("HIT".equals(input)) {
            player.setState(new DyingState(player));
        }
    }

    @Override
    public void exit() {
        // rien de spécial
    }
}
