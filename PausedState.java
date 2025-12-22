public class PausedState implements GameState {

    private final GameContext context;

    public PausedState(GameContext context) {
        this.context = context;
    }

    @Override
    public void enter() {
        System.out.println("Jeu en PAUSE");
        // afficher un menu pause (Reprendre, Menu principal)
    }

    @Override
    public void update() {
        // jeu figé, rien à mettre à jour
    }

    @Override
    public void handleInput(String input) {
        switch (input) {
            case "RESUME":
                context.setState(new PlayingState(context));
                break;
            case "BACK_TO_MENU":
                context.setState(new MenuState(context));
                break;
        }
    }

    @Override
    public void exit() {
        System.out.println("Sortie de la PAUSE");
    }
}
