public class Main {
    public static void main(String[] args) {
        GameContext game = new GameContext();
        PlayerContext player = new PlayerContext();
        // Lier les contextes pour que la mort du joueur notifie le GameContext
        player.setGameContext(game);

        game.handleInput("START");      // Menu -> Playing
        player.handleInput("RIGHT");    // Idle -> Running
        player.handleInput("JUMP");     // Running -> Jumping
        player.handleInput("HIT");      // Jumping -> Dying -> notifie GAME_OVER via PlayerContext
    }
}
