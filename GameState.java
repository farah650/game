public interface GameState {
    void enter();                // appelé quand on entre dans l'état
    void update();               // logique principale de l'état
    void handleInput(String input); // ex: "START", "PAUSE", "QUIT"
    void exit();                 // appelé quand on quitte l'état
}
