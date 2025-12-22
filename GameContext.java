public class GameContext {

    private GameState currentState;

    public GameContext() {
        // état initial : Menu
        setState(new MenuState(this));
    }

    public void setState(GameState newState) {
        String from = currentState == null ? "None" : currentState.getClass().getSimpleName();
        String to = newState == null ? "None" : newState.getClass().getSimpleName();
        System.out.println("Game state change: " + from + " -> " + to);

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

    public String getStateName() {
        return currentState == null ? "None" : currentState.getClass().getSimpleName();
    }
}
