public class PlayingState implements GameState {

    private final GameContext context;

    public PlayingState(GameContext context) {
        this.context = context;
    }

    @Override
    public void enter() {
        System.out.println("Entrée dans l'état PLAYING");
        // démarrer le niveau, timer, etc.
    }

    @Override
    public void update() {
        // logique principale du jeu (boucle de jeu, collisions, etc.)
    }

    @Override
    public void handleInput(String input) {
        switch (input) {
            case "PAUSE":
                context.setState(new PausedState(context));
                break;
            case "GAME_OVER":
                context.setState(new GameOverState(context));
                break;
            case "BACK_TO_MENU":
                context.setState(new MenuState(context));
                break;
        }
    }

    @Override
    public void exit() {
        System.out.println("Sortie de l'état PLAYING");
    }
}
