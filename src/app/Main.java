package app;

import controller.GameController;
import engine.Game;
import model.CellState;
import model.Player;
import strategy.ColumnWinningStrategy;
import strategy.DiagonalWinningStrategy;
import strategy.RowWinningStrategy;

/**
 * Application entry point.
 * <p>
 * Wires up all components — players, strategies, game engine, controller —
 * and starts the game loop.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Create players
        Player player1 = new Player("Player 1", CellState.X);
        Player player2 = new Player("Player 2", CellState.O);

        // 2. Build game with all winning strategies
        Game game = new Game.Builder()
                .boardSize(3)
                .addPlayer(player1)
                .addPlayer(player2)
                .addWinningStrategy(new RowWinningStrategy())
                .addWinningStrategy(new ColumnWinningStrategy())
                .addWinningStrategy(new DiagonalWinningStrategy())
                .build();

        // 3. Start the game
        GameController controller = new GameController(game);
        controller.startGame();
    }
}
