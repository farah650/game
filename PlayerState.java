public interface PlayerState {
    void enter();
    void update();
    void handleInput(String input); // ex: "LEFT", "RIGHT", "JUMP", "HIT"
    void exit();
}
