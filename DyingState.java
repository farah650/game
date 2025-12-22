public class DyingState implements PlayerState {

    private final PlayerContext player;

    public DyingState(PlayerContext player) {
        this.player = player;
    }

    @Override
    public void enter() {
        System.out.println("Player DYING");
        // lancer animation de mort, désactiver contrôles
        // notifier le GameContext que le joueur est mort (démo immédiate)
        player.notifyDeath();
    }

    @Override
    public void update() {
        // quand l'animation de mort est terminée,
        // nous pourrions différer la notification, mais pour la démo
        // notifyDeath() est appelée dans enter().
    }

    @Override
    public void handleInput(String input) {
        // aucune action du joueur pendant la mort
    }

    @Override
    public void exit() {
        // rien de spécial
    }
}
