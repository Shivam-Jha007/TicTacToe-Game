package controller;

import java.util.Scanner;

import exception.InvalidMoveException;
import model.GameState;
import model.Move;
import model.Player;
import engine.Game;

/**
 * Handles all user interaction and drives the game loop.
 * <p>
 * This is the only class that performs I/O (Scanner + System.out),
 * keeping the {@link Game} engine free of side effects.
 */
public class GameController {

    private final Game game;
    private final Scanner scanner;

    public GameController(Game game) {
        this.game = game;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the main game loop until a player wins or the board is full.
     */
    public void startGame() {
        printWelcome();

        while (game.getState() == GameState.IN_PROGRESS) {
            game.getBoard().display();

            Player current = game.getCurrentPlayer();
            System.out.println(">> " + current.getName() + "'s turn (" + current.getSymbol() + ")");

            Move move = readMove(current);
            if (move == null) continue; // invalid input, retry

            try {
                GameState result = game.makeMove(move);
                if (result == GameState.WIN) {
                    game.getBoard().display();
                    System.out.println("🎉 " + game.getWinner().getName() + " wins! Congratulations!");
                } else if (result == GameState.DRAW) {
                    game.getBoard().display();
                    System.out.println("🤝 It's a draw! Well played by both.");
                }
            } catch (InvalidMoveException e) {
                System.out.println("❌ Invalid move: " + e.getMessage());
            }
        }

        printMoveHistory();
    }

    // ── Private Helpers ──────────────────────────────────────

    /**
     * Prompts the player for row and column, returning a Move or null on bad input.
     */
    private Move readMove(Player player) {
        try {
            System.out.print("   Enter row: ");
            int row = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("   Enter col: ");
            int col = Integer.parseInt(scanner.nextLine().trim());

            return new Move(row, col, player);
        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter valid integers for row and column.");
            return null;
        }
    }

    private void printWelcome() {
        System.out.println();
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║        TIC  TAC  TOE  ENGINE      ║");
        System.out.println("║     OOP Design  ·  Strategy Pattern║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println();
    }

    private void printMoveHistory() {
        System.out.println();
        System.out.println("── Move History ────────────────────");
        var moves = game.getMoveHistory();
        for (int i = 0; i < moves.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + moves.get(i));
        }
        System.out.println("────────────────────────────────────");
    }
}
