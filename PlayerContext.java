public class PlayerContext {

    private PlayerState currentState;
    private GameContext gameContext; // facultatif - référence pour notifier le GameContext

    public PlayerContext() {
        setState(new IdleState(this));
    }

    public void setState(PlayerState newState) {
        if (currentState != null) {
            currentState.exit();
        }
        currentState = newState;
        if (currentState != null) {
            currentState.enter();
        }
    }

    public void update() {
        if (currentState != null) {
            currentState.update();
        }
    }

    public void handleInput(String input) {
        if (currentState != null) {
            currentState.handleInput(input);
        }
    }

    /**
     * Optionnel : lier le PlayerContext au GameContext afin de notifier
     * l'état du jeu (ex: GAME_OVER quand le joueur meurt).
     */
    public void setGameContext(GameContext gameContext) {
        this.gameContext = gameContext;
    }

    /**
     * Appelé quand le joueur meurt pour notifier le GameContext.
     */
    public void notifyDeath() {
        if (this.gameContext != null) {
            this.gameContext.handleInput("GAME_OVER");
        }
    }

    public String getStateName() {
        return currentState == null ? "None" : currentState.getClass().getSimpleName();
    }
}
