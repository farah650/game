public class GameOverState implements GameState {

    private final GameContext context;

    public GameOverState(GameContext context) {
        this.context = context;
    }

    @Override
    public void enter() {
        System.out.println("GAME OVER");
        // afficher l'écran de fin + score, boutons "Rejouer", "Menu"
    }

    @Override
    public void update() {
        // attente des choix du joueur
    }

    @Override
    public void handleInput(String input) {
        switch (input) {
            case "RESTART":
                context.setState(new PlayingState(context));
                break;
            case "BACK_TO_MENU":
                context.setState(new MenuState(context));
                break;
        }
    }

    @Override
    public void exit() {
        System.out.println("Sortie de GAME OVER");
    }
}
