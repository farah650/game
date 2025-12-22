public class MenuState implements GameState {

    private final GameContext context;

    public MenuState(GameContext context) {
        this.context = context;
    }

    @Override
    public void enter() {
        System.out.println("Entrée dans l'état MENU");
        // afficher ton écran de menu ici (scène JavaFX, etc.)
    }

    @Override
    public void update() {
        // logique du menu si besoin
    }

    @Override
    public void handleInput(String input) {
        switch (input) {
            case "START":
                context.setState(new PlayingState(context));
                break;
            case "QUIT":
                System.out.println("Quitter le jeu");
                // Platform.exit(); si JavaFX
                break;
        }
    }

    @Override
    public void exit() {
        System.out.println("Sortie de l'état MENU");
    }
}
